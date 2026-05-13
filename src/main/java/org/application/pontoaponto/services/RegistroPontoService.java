package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.repositories.RegistroPontoRepository;
import org.application.pontoaponto.services.exceptions.DatabaseException;
import org.application.pontoaponto.services.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;

@Service
public class RegistroPontoService {

    private final RegistroPontoRepository repository;

    public RegistroPontoService(RegistroPontoRepository repository) {
        this.repository = repository;
    }

    public org.springframework.data.domain.Page<RegistroPonto> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public RegistroPonto findById(Long id) {
        Optional<RegistroPonto> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public RegistroPonto insert(RegistroPonto obj) {
        return repository.save(obj);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    @Transactional
    public RegistroPonto update(Long id, RegistroPonto obj) {
        try {
            RegistroPonto entity = repository.getReferenceById(id);
            updateData(entity, obj);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(RegistroPonto entity, RegistroPonto obj) {
        entity.setFuncionario(obj.getFuncionario());
        entity.setTipoRegistro(obj.getTipoRegistro());
    }
}
