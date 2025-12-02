package in.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ecommerce.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {
	
}
