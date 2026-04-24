package org.application.pontoaponto.controllers;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.services.EscalaTrabalhoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/escalas")
public class EscalaTrabalhoController {

    private final EscalaTrabalhoService service;

    @Autowired
    public EscalaTrabalhoController(EscalaTrabalhoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<EscalaTrabalho>> findAll() {
        List<EscalaTrabalho> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<EscalaTrabalho> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> ResponseEntity.ok().body(obj))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<EscalaTrabalho> insert(@RequestBody EscalaTrabalho obj) {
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
    public ResponseEntity<EscalaTrabalho> update(@PathVariable Long id, @RequestBody EscalaTrabalho obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }
}
