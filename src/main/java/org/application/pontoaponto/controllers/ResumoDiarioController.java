package org.application.pontoaponto.controllers;

import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.services.ResumoDiarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/resumos-diarios")
public class ResumoDiarioController {

    private final ResumoDiarioService service;

    @Autowired
    public ResumoDiarioController(ResumoDiarioService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ResumoDiario>> findAll() {
        List<ResumoDiario> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<ResumoDiario> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> ResponseEntity.ok().body(obj))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ResumoDiario> insert(@RequestBody ResumoDiario obj) {
        obj = service.insert(obj);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getId()).toUri();
        return ResponseEntity.created(uri).body(obj);
    }

    @DeleteMapping(value = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(value = "/{id}")
    public ResponseEntity<ResumoDiario> update(@PathVariable Long id, @RequestBody ResumoDiario obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }
}
