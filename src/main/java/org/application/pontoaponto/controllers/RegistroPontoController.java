package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.RegistroPontoDTO;
import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.services.RegistroPontoService;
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
@RequestMapping(value = "/registros-ponto")
public class RegistroPontoController {

    private final RegistroPontoService service;

    public RegistroPontoController(RegistroPontoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<RegistroPontoDTO>>> findAll() {
        List<RegistroPonto> list = service.findAll();
        List<EntityModel<RegistroPontoDTO>> listModel = list.stream()
                .map(obj -> {
                    RegistroPontoDTO dto = new RegistroPontoDTO(obj);
                    return EntityModel.of(dto,
                            linkTo(methodOn(RegistroPontoController.class).findById(dto.id())).withSelfRel());
                })
                .collect(Collectors.toList());
        
        return ResponseEntity.ok().body(CollectionModel.of(listModel,
                linkTo(methodOn(RegistroPontoController.class).findAll()).withSelfRel()));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<RegistroPontoDTO>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> {
                    RegistroPontoDTO dto = new RegistroPontoDTO(obj);
                    return ResponseEntity.ok().body(EntityModel.of(dto,
                            linkTo(methodOn(RegistroPontoController.class).findById(id)).withSelfRel(),
                            linkTo(methodOn(RegistroPontoController.class).findAll()).withRel("all-registros")));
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
