package warehouse.space.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import warehouse.space.demo.domain.Product;
import warehouse.space.demo.dto.ProductDTO;
import warehouse.space.demo.service.ProductService;

import java.util.List;

@RestController
@RequestMapping("/product")
@CrossOrigin
@RequiredArgsConstructor
public class ProductController {

  private final ProductService service;

  @PostMapping
  public ResponseEntity<Product> save(@RequestBody ProductDTO productDTO){
    return new ResponseEntity<>(service.save(productDTO), HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Product> replace(@RequestParam Long id, @RequestBody ProductDTO productDTO){
    return ResponseEntity.ok(service.replace(id, productDTO));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Product> findById(@RequestParam Long id){
    return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<Product>> findAll(){
    return ResponseEntity.ok(service.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@RequestParam Long id){
    service.destroy(id);
    return ResponseEntity.noContent().build();
  }


}
