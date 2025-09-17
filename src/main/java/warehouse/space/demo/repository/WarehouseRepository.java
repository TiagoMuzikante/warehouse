package warehouse.space.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import warehouse.space.demo.domain.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}
