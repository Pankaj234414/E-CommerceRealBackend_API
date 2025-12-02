package in.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import in.ecommerce.dto.ProductRequestDTO;
import in.ecommerce.dto.ProductSearchResponseDTO;
import in.ecommerce.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/search")
    public ResponseEntity<Page<ProductSearchResponseDTO>> search(
            @RequestParam("keyword") String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "5") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(productService.searchProducts(keyword, pageable));
    }


    @PostMapping
    public ResponseEntity<ProductSearchResponseDTO> addProduct(
            @RequestBody ProductRequestDTO dto) {
        ProductSearchResponseDTO savedProduct = productService.addProduct(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }
}
