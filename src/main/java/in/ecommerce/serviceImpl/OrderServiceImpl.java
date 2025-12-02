package in.ecommerce.serviceImpl;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import in.banking.dto.FundTransferDTO;
import in.ecommerce.client.BankClient;
import in.ecommerce.dto.OrderItemDTO;
import in.ecommerce.dto.OrderRequestDTO;
import in.ecommerce.dto.OrderResponseDTO;
import in.ecommerce.dto.ProductOrderDTO;
import in.ecommerce.entity.Order;
import in.ecommerce.entity.OrderItem;
import in.ecommerce.entity.Product;
import in.ecommerce.repository.OrderRepository;
import in.ecommerce.repository.ProductRepository;
import in.ecommerce.repository.UserRepository;
import in.ecommerce.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {

    @Autowired private UserRepository userRepository;
    @Autowired private ProductRepository productRepository;
    @Autowired private OrderRepository orderRepository;
    @Autowired private BankClient bankClient;

    @Transactional
    @Override
    public OrderResponseDTO placeOrder(OrderRequestDTO orderRequest) {
        in.ecommerce.entity.User user = userRepository.findById(orderRequest.getUserId())
                .orElseThrow(() -> new RuntimeException("User not found"));

        Order order = new Order();
        order.setUser(user);
        order.setAccountNumber(orderRequest.getAccountNumber());
        order.setOrderDate(LocalDateTime.now());

        List<OrderItem> items = new ArrayList<>();
        List<OrderItemDTO> itemDTOs = new ArrayList<>();
        double total = 0;

        for (ProductOrderDTO itemReq : orderRequest.getProducts()) {
            Product product = productRepository.findById(itemReq.getProductId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setQuantity(itemReq.getQuantity());
            item.setOrder(order);

            items.add(item);

            double itemTotal = product.getPrice() * itemReq.getQuantity();
            total += itemTotal;

            OrderItemDTO itemDTO = new OrderItemDTO(
                product.getId(),
                product.getName(),
                itemReq.getQuantity(),
                product.getPrice()
            );
            itemDTOs.add(itemDTO);
        }

        // Call Banking Service to transfer funds
        FundTransferDTO fundTransfer = new FundTransferDTO();
        fundTransfer.setFromAccount(orderRequest.getAccountNumber());
        fundTransfer.setToAccount("242615876358"); 
        fundTransfer.setAmount(total);

        ResponseEntity<String> response = bankClient.transferAmount(fundTransfer);

        if (!response.getStatusCode().is2xxSuccessful()) {
            throw new RuntimeException("Payment failed: " + response.getBody());
        }

        order.setItems(items);
        order.setTotalPrice(total);
        Order savedOrder = orderRepository.save(order);

        return new OrderResponseDTO(
                savedOrder.getId(),
                user.getName(),
                savedOrder.getOrderDate(),
                itemDTOs,
                total
        );
    }

    @Override
    public Page<OrderResponseDTO> getOrderHistory(Long userId, Pageable pageable) {
        Page<Order> orders = orderRepository.findByUserId(userId, pageable);
        return orders.map(order -> {
            List<OrderItemDTO> itemDTOs = order.getItems().stream()
                    .map(i -> new OrderItemDTO(
                            i.getProduct().getId(),
                            i.getProduct().getName(),
                            i.getQuantity(),
                            i.getProduct().getPrice()
                    ))
                    .collect(Collectors.toList());
            return new OrderResponseDTO(
                    order.getId(),
                    order.getUser().getName(),
                    order.getOrderDate(),
                    itemDTOs,
                    order.getTotalPrice()
            );
        });
    }
}
