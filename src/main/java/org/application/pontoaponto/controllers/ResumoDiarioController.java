package org.application.pontoaponto.controllers;

import org.application.pontoaponto.dtos.ResumoDiarioDTO;
import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.services.ResumoDiarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping(value = "/resumos-diarios")
public class ResumoDiarioController {

    private final ResumoDiarioService service;

    @Autowired
    public ResumoDiarioController(ResumoDiarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ResumoDiarioDTO>> findAll() {
        List<ResumoDiario> list = service.findAll();
        List<ResumoDiarioDTO> listDto = list.stream().map(ResumoDiarioDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ResumoDiarioDTO> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> ResponseEntity.ok().body(new ResumoDiarioDTO(obj)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping(value = "/processar/{funcionarioId}/{data}")
    public ResponseEntity<ResumoDiarioDTO> processar(
            @PathVariable Long funcionarioId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        ResumoDiario obj = service.gerarResumoDiario(funcionarioId, data);
        return ResponseEntity.ok().body(new ResumoDiarioDTO(obj));
    }

    @PostMapping
    public ResponseEntity<ResumoDiarioDTO> insert(@RequestBody ResumoDiario obj) {
        obj = service.insert(obj);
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
    public ResponseEntity<ResumoDiarioDTO> update(@PathVariable Long id, @RequestBody ResumoDiario obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(new ResumoDiarioDTO(obj));
    }
}
