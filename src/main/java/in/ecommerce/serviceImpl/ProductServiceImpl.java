package in.ecommerce.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import in.ecommerce.dto.ProductRequestDTO;
import in.ecommerce.dto.ProductSearchResponseDTO;
import in.ecommerce.entity.Category;
import in.ecommerce.entity.Product;
import in.ecommerce.repository.CategoryRepository;
import in.ecommerce.repository.ProductRepository;
import in.ecommerce.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired 
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Page<ProductSearchResponseDTO> searchProducts(String keyword, Pageable pageable) {
        return productRepository.findByNameContainingIgnoreCase(keyword, pageable)
                .map(p -> new ProductSearchResponseDTO(
                        p.getId(),
                        p.getName(),
                        p.getDescription(),
                        p.getPrice(),
                        p.getCategory().getName()
                ));
    }

    @Override
    public ProductSearchResponseDTO addProduct(ProductRequestDTO dto) {
        Category category = categoryRepository.findById(dto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found with id: " + dto.getCategoryId()));

        Product product = new Product();
        product.setName(dto.getName());
        product.setDescription(dto.getDescription());
        product.setPrice(dto.getPrice());
        product.setCategory(category);

        Product savedProduct = productRepository.save(product);

        return new ProductSearchResponseDTO(
                savedProduct.getId(),
                savedProduct.getName(),
                savedProduct.getDescription(),
                savedProduct.getPrice(),
                savedProduct.getCategory().getName()
        );
    }
}
