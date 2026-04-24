package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.repositories.RegistroPontoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class RegistroPontoService {

    private final RegistroPontoRepository repository;

    @Autowired
    public RegistroPontoService(RegistroPontoRepository repository) {
        this.repository = repository;
    }

    public List<RegistroPonto> findAll() {
        return repository.findAll();
    }

    public Optional<RegistroPonto> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public RegistroPonto insert(RegistroPonto obj) {
        return repository.save(obj);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public RegistroPonto update(Long id, RegistroPonto obj) {
        RegistroPonto entity = repository.getReferenceById(id);
        updateData(entity, obj);
        return repository.save(entity);
    }

    private void updateData(RegistroPonto entity, RegistroPonto obj) {
        entity.setFuncionario(obj.getFuncionario());
        entity.setTipoRegistro(obj.getTipoRegistro());
    }
}
