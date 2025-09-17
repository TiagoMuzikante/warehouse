package warehouse.space.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import warehouse.space.demo.domain.Shipment;
import warehouse.space.demo.dto.ShipmentDTO;
import warehouse.space.demo.repository.ShipmentRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ShipmentService {

  private final ShipmentRepository repository;

  public Shipment save(ShipmentDTO shipmentDTO){
    return repository.save(Shipment.builder().Status(shipmentDTO.status()).products(shipmentDTO.products()).build());
  }

  public Shipment findById(Long id){
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
  }

  public List<Shipment> findAll(){
    return repository.findAll();
  }

  public Shipment replace(Long id, ShipmentDTO shipmentDTO){
    return repository.save(Shipment.builder().id(id).Status(shipmentDTO.status()).products(shipmentDTO.products()).build());
  }

  public void destroy(Long id){
    repository.deleteById(id);
  }


}
