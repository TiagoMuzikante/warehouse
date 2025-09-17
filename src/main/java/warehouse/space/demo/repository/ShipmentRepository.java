package warehouse.space.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import warehouse.space.demo.domain.Shipment;

public interface ShipmentRepository extends JpaRepository<Shipment, Long> {
}
