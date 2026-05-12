package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.FuncionarioDTO;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.services.FuncionarioService;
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
@RequestMapping(value = "/funcionarios")
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<CollectionModel<EntityModel<FuncionarioDTO>>> findAll() {
        List<Funcionario> list = service.findAll();
        List<EntityModel<FuncionarioDTO>> listModel = list.stream()
                .map(obj -> {
                    FuncionarioDTO dto = new FuncionarioDTO(obj);
                    return EntityModel.of(dto,
                            linkTo(methodOn(FuncionarioController.class).findById(dto.id())).withSelfRel());
                })
                .collect(Collectors.toList());
        
        return ResponseEntity.ok().body(CollectionModel.of(listModel,
                linkTo(methodOn(FuncionarioController.class).findAll()).withSelfRel()));
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<FuncionarioDTO>> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> {
                    FuncionarioDTO dto = new FuncionarioDTO(obj);
                    return ResponseEntity.ok().body(EntityModel.of(dto,
                            linkTo(methodOn(FuncionarioController.class).findById(id)).withSelfRel(),
                            linkTo(methodOn(FuncionarioController.class).findAll()).withRel("all-funcionarios")));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<FuncionarioDTO> insert(@RequestBody Funcionario obj) {
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new FuncionarioDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<FuncionarioDTO> update(@PathVariable Long id, @RequestBody Funcionario obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(new FuncionarioDTO(obj));
    }
}
