package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.EscalaTrabalhoDTO;
import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.services.EscalaTrabalhoService;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/escalas")
public class EscalaTrabalhoController {

    private final EscalaTrabalhoService service;

    public EscalaTrabalhoController(EscalaTrabalhoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<EscalaTrabalhoDTO>>> findAll() {
        List<EscalaTrabalho> list = service.findAll();
        List<EntityModel<EscalaTrabalhoDTO>> listModel = list.stream()
                .map(obj -> {
                    EscalaTrabalhoDTO dto = new EscalaTrabalhoDTO(obj);
                    return EntityModel.of(dto,
                            linkTo(methodOn(EscalaTrabalhoController.class).findById(dto.id())).withSelfRel());
                })
                .collect(Collectors.toList());
        
        return ResponseEntity.ok().body(CollectionModel.of(listModel,
                linkTo(methodOn(EscalaTrabalhoController.class).findAll()).withSelfRel()));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<EscalaTrabalhoDTO>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> {
                    EscalaTrabalhoDTO dto = new EscalaTrabalhoDTO(obj);
                    return ResponseEntity.ok().body(EntityModel.of(dto,
                            linkTo(methodOn(EscalaTrabalhoController.class).findById(id)).withSelfRel(),
                            linkTo(methodOn(EscalaTrabalhoController.class).findAll()).withRel("all-escalas")));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EscalaTrabalhoDTO> insert(@RequestBody EscalaTrabalho obj) {
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new EscalaTrabalhoDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<EscalaTrabalhoDTO> update(@PathVariable Long id, @RequestBody EscalaTrabalho obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(new EscalaTrabalhoDTO(obj));
    }
}
