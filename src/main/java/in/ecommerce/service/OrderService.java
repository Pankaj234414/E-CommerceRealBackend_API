package in.ecommerce.service;

import in.ecommerce.dto.OrderRequestDTO;
import in.ecommerce.dto.OrderResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface OrderService {
    OrderResponseDTO placeOrder(OrderRequestDTO orderRequest);
    Page<OrderResponseDTO> getOrderHistory(Long userId, Pageable pageable);
}
