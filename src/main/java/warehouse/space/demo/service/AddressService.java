package warehouse.space.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import warehouse.space.demo.domain.Address;
import warehouse.space.demo.dto.AddressDTO;
import warehouse.space.demo.repository.AddressRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AddressService {

  private final AddressRepository repository;

  public Address save(AddressDTO addressDTO){
    return repository.save(Address.builder().street(addressDTO.street()).city(addressDTO.city()).build());
  }

  public Address findById(Long id){
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
  }

  public List<Address> findAll(){
    return repository.findAll();
  }

  public Address replace(Long id, AddressDTO addressDTO){
    return repository.save(Address.builder().id(id).street(addressDTO.street()).city(addressDTO.city()).build());
  }

  public void destroy(Long id){
    repository.deleteById(id);
  }

}
