package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.EscalaTrabalhoDTO;
import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.services.EscalaTrabalhoService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;

@RestController
@RequestMapping(value = "/escalas")
public class EscalaTrabalhoController {

    private final EscalaTrabalhoService service;

    public EscalaTrabalhoController(EscalaTrabalhoService service) {
        this.service = service;
    }

    @GetMapping
    @SuppressWarnings("null")
    public ResponseEntity<PagedModel<EntityModel<EscalaTrabalhoDTO>>> findAll(
            Pageable pageable, 
            PagedResourcesAssembler<EscalaTrabalho> assembler) {
        Page<EscalaTrabalho> page = service.findAll(pageable);
        
        PagedModel<EntityModel<EscalaTrabalhoDTO>> pagedModel = assembler.toModel(page, 
                obj -> EntityModel.of(new EscalaTrabalhoDTO(obj),
                        linkTo(methodOn(EscalaTrabalhoController.class).findById(obj.getId())).withSelfRel()));
        
        return ResponseEntity.ok(pagedModel);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<EscalaTrabalhoDTO>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> {
                    EscalaTrabalhoDTO dto = new EscalaTrabalhoDTO(obj);
                    return ResponseEntity.ok(EntityModel.of(dto,
                            linkTo(methodOn(EscalaTrabalhoController.class).findById(id)).withSelfRel(),
                            linkTo(EscalaTrabalhoController.class).withRel("all-escalas")));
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
