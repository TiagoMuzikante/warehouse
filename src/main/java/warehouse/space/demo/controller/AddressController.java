package warehouse.space.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import warehouse.space.demo.domain.Address;
import warehouse.space.demo.dto.AddressDTO;
import warehouse.space.demo.service.AddressService;

import java.util.List;

@RestController
@RequestMapping("/address")
@RequiredArgsConstructor
@CrossOrigin
public class AddressController {

  private final AddressService service;

  @PostMapping
  public ResponseEntity<Address> save(@RequestBody AddressDTO addressDTO){
    return new ResponseEntity<>(service.save(addressDTO), HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Address> replace(@RequestParam Long id, @RequestBody AddressDTO addressDTO){
    return ResponseEntity.ok(service.replace(id, addressDTO));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Address> findById(@RequestParam Long id){
    return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<Address>> findAll(){
    return ResponseEntity.ok(service.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@RequestParam Long id){
    service.destroy(id);
    return ResponseEntity.noContent().build();
  }

}
