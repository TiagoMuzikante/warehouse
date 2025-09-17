package warehouse.space.demo.dto;

import warehouse.space.demo.domain.Product;

import java.util.List;

public record ShipmentDTO(Long id, String status, List<Product> products) {
}
