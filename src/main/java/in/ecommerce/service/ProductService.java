package in.ecommerce.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import in.ecommerce.dto.ProductRequestDTO;
import in.ecommerce.dto.ProductSearchResponseDTO;

public interface ProductService {
    Page<ProductSearchResponseDTO> searchProducts(String keyword, Pageable pageable);
        
    ProductSearchResponseDTO addProduct(ProductRequestDTO dto);
}
