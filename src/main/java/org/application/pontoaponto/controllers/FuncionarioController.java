package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.FuncionarioDTO;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.services.FuncionarioService;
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
@RequestMapping(value = "/funcionarios")
public class FuncionarioController {

    private final FuncionarioService service;

    public FuncionarioController(FuncionarioService service) {
        this.service = service;
    }

    @GetMapping
    @SuppressWarnings("null")
    public ResponseEntity<PagedModel<EntityModel<FuncionarioDTO>>> findAll(
            Pageable pageable, 
            PagedResourcesAssembler<Funcionario> assembler) {
        Page<Funcionario> page = service.findAll(pageable);
        
        PagedModel<EntityModel<FuncionarioDTO>> pagedModel = assembler.toModel(page, 
                obj -> EntityModel.of(new FuncionarioDTO(obj),
                        linkTo(methodOn(FuncionarioController.class).findById(obj.getId())).withSelfRel()));
        
        return ResponseEntity.ok(pagedModel);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<FuncionarioDTO>> findById(@PathVariable Long id) {
        Funcionario obj = service.findById(id);
        FuncionarioDTO dto = new FuncionarioDTO(obj);
        return ResponseEntity.ok(EntityModel.of(dto,
                linkTo(methodOn(FuncionarioController.class).findById(id)).withSelfRel(),
                linkTo(FuncionarioController.class).withRel("all-funcionarios")));
    }

    @GetMapping(value = "/search-name/{id}")
    public ResponseEntity<String> findNomeById(@PathVariable Long id) {
        String nome = service.findNomeById(id);
        return ResponseEntity.ok().body(nome);
    }

    @PostMapping
    public ResponseEntity<FuncionarioDTO> insert(@RequestBody FuncionarioDTO dto) {
        Funcionario obj = service.insert(dto);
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
    public ResponseEntity<FuncionarioDTO> update(@PathVariable Long id, @RequestBody FuncionarioDTO dto) {
        Funcionario obj = service.update(id, dto);
        return ResponseEntity.ok().body(new FuncionarioDTO(obj));
    }
}
