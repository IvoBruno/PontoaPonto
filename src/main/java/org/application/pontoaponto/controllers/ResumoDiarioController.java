package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.ResumoDiarioDTO;
import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.services.ResumoDiarioService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.time.LocalDate;

@RestController
@RequestMapping(value = "/resumos-diarios")
public class ResumoDiarioController {

    private final ResumoDiarioService service;

    public ResumoDiarioController(ResumoDiarioService service) {
        this.service = service;
    }

    @GetMapping
    @SuppressWarnings("null")
    public ResponseEntity<PagedModel<EntityModel<ResumoDiarioDTO>>> findAll(
            Pageable pageable, 
            PagedResourcesAssembler<ResumoDiario> assembler) {
        Page<ResumoDiario> page = service.findAll(pageable);
        
        PagedModel<EntityModel<ResumoDiarioDTO>> pagedModel = assembler.toModel(page, 
                obj -> EntityModel.of(new ResumoDiarioDTO(obj),
                        linkTo(methodOn(ResumoDiarioController.class).findById(obj.getId())).withSelfRel()));
        
        return ResponseEntity.ok(pagedModel);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EntityModel<ResumoDiarioDTO>> findById(@PathVariable Long id) {
        ResumoDiario obj = service.findById(id);
        ResumoDiarioDTO dto = new ResumoDiarioDTO(obj);
        return ResponseEntity.ok(EntityModel.of(dto,
                linkTo(methodOn(ResumoDiarioController.class).findById(id)).withSelfRel(),
                linkTo(ResumoDiarioController.class).withRel("all-resumos")));
    }

    @PostMapping(value = "/geracoes")
    public ResponseEntity<ResumoDiarioDTO> gerar(
            @RequestParam Long funcionarioId,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        ResumoDiario obj = service.gerarResumoDiario(funcionarioId, data);
        URI uri = ServletUriComponentsBuilder.fromCurrentContextPath().path("/resumos-diarios/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new ResumoDiarioDTO(obj));
    }

    @PostMapping
    public ResponseEntity<ResumoDiarioDTO> insert(@RequestBody ResumoDiarioDTO dto) {
        ResumoDiario obj = service.insert(dto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(new ResumoDiarioDTO(obj));
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ResumoDiarioDTO> update(@PathVariable Long id, @RequestBody ResumoDiarioDTO dto) {
        ResumoDiario obj = service.update(id, dto);
        return ResponseEntity.ok().body(new ResumoDiarioDTO(obj));
    }
}
