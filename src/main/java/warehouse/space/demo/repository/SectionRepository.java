package warehouse.space.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import warehouse.space.demo.domain.Section;

public interface SectionRepository extends JpaRepository<Section, Long > {
}
