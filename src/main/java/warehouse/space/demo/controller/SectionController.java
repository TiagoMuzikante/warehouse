package warehouse.space.demo.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import warehouse.space.demo.domain.Section;
import warehouse.space.demo.dto.SectionDTO;
import warehouse.space.demo.service.SectionService;

import java.util.List;

@RequestMapping("/section")
@CrossOrigin
@RequiredArgsConstructor
@RestController
public class SectionController {

  private final SectionService service;

  @PostMapping
  public ResponseEntity<Section> save(@RequestBody SectionDTO sectionDTO){
    return new ResponseEntity<>(service.save(sectionDTO), HttpStatus.CREATED);
  }

  @PatchMapping("/{id}")
  public ResponseEntity<Section> replace(@RequestParam Long id, @RequestBody SectionDTO sectionDTO){
    return ResponseEntity.ok(service.replace(id, sectionDTO));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Section> findById(@RequestParam Long id){
    return ResponseEntity.ok(service.findById(id));
  }

  @GetMapping
  public ResponseEntity<List<Section>> findAll(){
    return ResponseEntity.ok(service.findAll());
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> destroy(@RequestParam Long id){
    service.destroy(id);
    return ResponseEntity.noContent().build();
  }

}
