package warehouse.space.demo.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import warehouse.space.demo.domain.Section;
import warehouse.space.demo.dto.SectionDTO;
import warehouse.space.demo.repository.SectionRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SectionService {

  private final SectionRepository repository;

  public Section save(SectionDTO sectionDTO){
    return repository.save(Section.builder().code(sectionDTO.code()).warehouse(sectionDTO.warehouse()).build());
  }

  public Section findById(Long id){
    return repository.findById(id).orElseThrow(() -> new RuntimeException("Não encontrado"));
  }

  public List<Section> findAll(){
    return repository.findAll();
  }

  public Section replace(Long id, SectionDTO sectionDTO){
    return repository.save(Section.builder().id(id).code(sectionDTO.code()).warehouse(sectionDTO.warehouse()).build());
  }

  public void destroy(Long id){
    repository.deleteById(id);
  }

}
