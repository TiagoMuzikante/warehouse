package warehouse.space.demo.dto;

import warehouse.space.demo.domain.Address;
import warehouse.space.demo.domain.Section;

import java.util.List;

public record WarehouseDTO(Long id, String name, Address address, List<Section> sections) {
}
