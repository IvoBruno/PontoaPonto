package org.application.pontoaponto.controllers.views;

import org.application.pontoaponto.projections.RelatorioPontoDetalhadoProjection;
import org.application.pontoaponto.repositories.views.RelatorioPontoDetalhadoRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping(value = "/relatorio-detalhado")
public class RelatorioPontoDetalhadoController {

    private final RelatorioPontoDetalhadoRepository repository;

    public RelatorioPontoDetalhadoController(RelatorioPontoDetalhadoRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public ResponseEntity<List<RelatorioPontoDetalhadoProjection>> findAll() {
        return ResponseEntity.ok().body(repository.findAllNative());
    }
}
