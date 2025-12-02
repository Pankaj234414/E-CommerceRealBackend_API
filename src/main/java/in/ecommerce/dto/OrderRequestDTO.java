package in.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;

public class OrderRequestDTO {

    @NotNull(message = "userId must not be null")
    private Long userId;

    @NotBlank(message = "accountNumber must not be blank")
    private String accountNumber;

    @NotEmpty(message = "products must not be empty")
    private List<ProductOrderDTO> products;

    public OrderRequestDTO() {
    }

    public OrderRequestDTO(@NotNull Long userId, @NotBlank String accountNumber, @NotEmpty List<ProductOrderDTO> products) {
        this.userId = userId;
        this.accountNumber = accountNumber;
        this.products = products;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public List<ProductOrderDTO> getProducts() {
        return products;
    }

    public void setProducts(List<ProductOrderDTO> products) {
        this.products = products;
    }
}
