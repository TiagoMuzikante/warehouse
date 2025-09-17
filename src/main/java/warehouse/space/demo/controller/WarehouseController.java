package warehouse.space.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import warehouse.space.demo.domain.Warehouse;
import warehouse.space.demo.dto.WarehouseDTO;
import warehouse.space.demo.service.WarehouseService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@CrossOrigin
@RequestMapping("/warehouse")
public class WarehouseController {

  private final WarehouseService service;

  @PostMapping
  public ResponseEntity<Warehouse> save(@RequestBody WarehouseDTO warehouseDTO){
    return new ResponseEntity<>(service.save(warehouseDTO), HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Warehouse> replace(@RequestParam Long id, @RequestBody WarehouseDTO warehouseDTO){
    return ResponseEntity.ok(service.replace(id, warehouseDTO));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Warehouse> findById(@RequestParam Long id){
    return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<Warehouse>> findAll(){
    return ResponseEntity.ok(service.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@RequestParam Long id){
    service.destroy(id);
    return ResponseEntity.noContent().build();
  }


}
