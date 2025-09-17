package warehouse.space.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import warehouse.space.demo.domain.Product;
import warehouse.space.demo.dto.ProductDTO;
import warehouse.space.demo.repository.ProductRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

  private final ProductRepository repository;

  public Product save(ProductDTO productDTO){
    return repository.save(Product.builder().name(productDTO.name()).sku(productDTO.sku()).shipments(productDTO.shipments()).build());
  }

  public Product findById(Long id){
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
  }

  public List<Product> findAll(){
    return repository.findAll();
  }

  public Product replace(Long id, ProductDTO productDTO){
    return repository.save(Product.builder().id(id).name(productDTO.name()).sku(productDTO.sku()).shipments(productDTO.shipments()).build());
  }

  public void destroy(Long id){
    repository.deleteById(id);
  }



}
