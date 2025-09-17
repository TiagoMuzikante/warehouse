package warehouse.space.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import warehouse.space.demo.domain.Shipment;
import warehouse.space.demo.dto.ShipmentDTO;
import warehouse.space.demo.service.ShipmentService;

import java.util.List;

@RequiredArgsConstructor
@RequestMapping("shipment")
@CrossOrigin
@RestController
public class ShipmentController {

  private final ShipmentService service;

  @PostMapping
  public ResponseEntity<Shipment> save(@RequestBody ShipmentDTO shipmentDTO){
    return new ResponseEntity<>(service.save(shipmentDTO), HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Shipment> replace(@RequestParam Long id, @RequestBody ShipmentDTO shipmentDTO){
    return ResponseEntity.ok(service.replace(id, shipmentDTO));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Shipment> findById(@RequestParam Long id){
    return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<Shipment>> findAll(){
    return ResponseEntity.ok(service.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@RequestParam Long id){
    service.destroy(id);
    return ResponseEntity.noContent().build();
  }


}
