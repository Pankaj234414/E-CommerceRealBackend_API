package in.ecommerce.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class ProductRequestDTO {
 @NotBlank
 private String name;

 @NotBlank
 private String description;

 @Positive
 private double price;

 @NotNull
 private Long categoryId;
 
 public ProductRequestDTO() {
	 
 }

public ProductRequestDTO(@NotBlank String name, @NotBlank String description, @Positive double price,
		@NotNull Long categoryId) {
	super();
	this.name = name;
	this.description = description;
	this.price = price;
	this.categoryId = categoryId;
}

public String getName() {
	return name;
}

public void setName(String name) {
	this.name = name;
}

public String getDescription() {
	return description;
}

public void setDescription(String description) {
	this.description = description;
}

public double getPrice() {
	return price;
}

public void setPrice(double price) {
	this.price = price;
}

public Long getCategoryId() {
	return categoryId;
}

public void setCategoryId(Long categoryId) {
	this.categoryId = categoryId;
}
 
 
}
