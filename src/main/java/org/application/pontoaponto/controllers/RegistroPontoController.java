package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.RegistroPontoDTO;
import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.services.RegistroPontoService;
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
@RequestMapping(value = "/registros-ponto")
public class RegistroPontoController {

    private final RegistroPontoService service;

    public RegistroPontoController(RegistroPontoService service) {
        this.service = service;
    }

    @GetMapping
    @SuppressWarnings("null")
    public ResponseEntity<PagedModel<EntityModel<RegistroPontoDTO>>> findAll(
            Pageable pageable, 
            PagedResourcesAssembler<RegistroPonto> assembler) {
        Page<RegistroPonto> page = service.findAll(pageable);
        
        PagedModel<EntityModel<RegistroPontoDTO>> pagedModel = assembler.toModel(page, 
                obj -> EntityModel.of(new RegistroPontoDTO(obj),
                        linkTo(methodOn(RegistroPontoController.class).findById(obj.getId())).withSelfRel()));
        
        return ResponseEntity.ok(pagedModel);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<RegistroPontoDTO>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> {
                    RegistroPontoDTO dto = new RegistroPontoDTO(obj);
                    return ResponseEntity.ok(EntityModel.of(dto,
                            linkTo(methodOn(RegistroPontoController.class).findById(id)).withSelfRel(),
                            linkTo(RegistroPontoController.class).withRel("all-registros")));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RegistroPontoDTO> insert(@RequestBody RegistroPonto obj) {
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new RegistroPontoDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<RegistroPontoDTO> update(@PathVariable Long id, @RequestBody RegistroPonto obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(new RegistroPontoDTO(obj));
    }
}
