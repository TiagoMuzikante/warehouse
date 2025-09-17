package warehouse.space.demo.dto;

import warehouse.space.demo.domain.Shipment;

import java.util.List;

public record ProductDTO(Long id, String sku, String name, List<Shipment> shipments) {
}
