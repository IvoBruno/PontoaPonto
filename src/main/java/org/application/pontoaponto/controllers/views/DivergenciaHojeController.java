package org.application.pontoaponto.controllers.views;

import org.application.pontoaponto.projections.DivergenciaHojeProjection;
import org.application.pontoaponto.repositories.views.DivergenciaHojeRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping(value = "/divergencias-hoje")
public class DivergenciaHojeController {

    private final DivergenciaHojeRepository repository;

    public DivergenciaHojeController(DivergenciaHojeRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<DivergenciaHojeProjection>> findAll() {
        return ResponseEntity.ok().body(repository.findAllNative());
    }
}
