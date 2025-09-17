package warehouse.space.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import warehouse.space.demo.domain.Address;

public interface AddressRepository extends JpaRepository<Address, Long> {
}
