package warehouse.space.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import warehouse.space.demo.domain.Warehouse;
import warehouse.space.demo.dto.WarehouseDTO;
import warehouse.space.demo.repository.WarehouseRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class WarehouseService {

  private final WarehouseRepository repository;


  public Warehouse save(WarehouseDTO warehouseDto){
    return repository.save(Warehouse.builder().name(warehouseDto.name()).sections(warehouseDto.sections()).build());
  }

  public Warehouse findById(Long id){
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
  }

  public List<Warehouse> findAll(){
    return repository.findAll();
  }

  public Warehouse replace(Long id, WarehouseDTO warehouseDto){
    return repository.save(Warehouse.builder().id(id).name(warehouseDto.name()).sections(warehouseDto.sections()).build());
  }

  public void destroy(Long id){
    repository.deleteById(id);
  }


}
