package warehouse.space.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import warehouse.space.demo.domain.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
