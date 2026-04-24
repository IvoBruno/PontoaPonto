package org.application.pontoaponto.controllers;

import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.services.RegistroPontoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping(value = "/registros-ponto")
public class RegistroPontoController {

    private final RegistroPontoService service;

    @Autowired
    public RegistroPontoController(RegistroPontoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<RegistroPonto>> findAll() {
        List<RegistroPonto> list = service.findAll();
        return ResponseEntity.ok().body(list);
    }

    @GetMapping(value = "/{id}")
    public ResponseEntity<RegistroPonto> findById(@PathVariable Long id) {
        return service.findById(id)
                .map(obj -> ResponseEntity.ok().body(obj))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<RegistroPonto> insert(@RequestBody RegistroPonto obj) {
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
    public ResponseEntity<RegistroPonto> update(@PathVariable Long id, @RequestBody RegistroPonto obj) {
        obj = service.update(id, obj);
        return ResponseEntity.ok().body(obj);
    }
}
