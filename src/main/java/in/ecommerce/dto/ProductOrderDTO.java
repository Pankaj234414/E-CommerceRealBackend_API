package in.ecommerce.dto;

public class ProductOrderDTO {
    private Long productId;
    private Integer quantity;

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public ProductOrderDTO(Long productId, int quantity) {
		super();
		this.productId = productId;
		this.quantity = quantity;
	}

	public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public ProductOrderDTO() {
    	
    }
}