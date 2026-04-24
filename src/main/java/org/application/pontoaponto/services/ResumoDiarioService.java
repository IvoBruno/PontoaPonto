package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.repositories.ResumoDiarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class ResumoDiarioService {

    private final ResumoDiarioRepository repository;

    @Autowired
    public ResumoDiarioService(ResumoDiarioRepository repository) {
        this.repository = repository;
    }

    public List<ResumoDiario> findAll() {
        return repository.findAll();
    }

    public Optional<ResumoDiario> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public ResumoDiario insert(ResumoDiario obj) {
        return repository.save(obj);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public ResumoDiario update(Long id, ResumoDiario obj) {
        ResumoDiario entity = repository.getReferenceById(id);
        updateData(entity, obj);
        return repository.save(entity);
    }

    private void updateData(ResumoDiario entity, ResumoDiario obj) {
        entity.setFuncionario(obj.getFuncionario());
        entity.setTipoDivergencia(obj.getTipoDivergencia());
        entity.setStatus(obj.getStatus());
        // minutosTrabalhados and minutosDivergencia don't have setters currently
    }
}
