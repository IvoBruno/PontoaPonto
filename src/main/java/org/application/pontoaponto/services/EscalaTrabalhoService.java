package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.repositories.EscalaTrabalhoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EscalaTrabalhoService {

    private final EscalaTrabalhoRepository repository;

    @Autowired
    public EscalaTrabalhoService(EscalaTrabalhoRepository repository) {
        this.repository = repository;
    }

    public List<EscalaTrabalho> findAll() {
        return repository.findAll();
    }

    public Optional<EscalaTrabalho> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public EscalaTrabalho insert(EscalaTrabalho obj) {
        return repository.save(obj);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public EscalaTrabalho update(Long id, EscalaTrabalho obj) {
        EscalaTrabalho entity = repository.getReferenceById(id);
        updateData(entity, obj);
        return repository.save(entity);
    }

    private void updateData(EscalaTrabalho entity, EscalaTrabalho obj) {
        entity.setDescricao(obj.getDescricao());
        entity.setHoraEntradaEsperada(obj.getHoraEntradaEsperada());
        entity.setHoraSaidaEsperada(obj.getHoraSaidaEsperada());
        entity.setCargaHorariaMinutos(obj.getCargaHorariaMinutos());
        entity.setMinutosTolerancia(obj.getMinutosTolerancia());
    }
}
