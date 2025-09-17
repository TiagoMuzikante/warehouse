package warehouse.space.demo.domain;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Shipment {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToMany
  @JoinTable(name = "shipment_products", joinColumns = @JoinColumn(name = "shipment_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
  private List<Product> products;

  private String Status;

}
