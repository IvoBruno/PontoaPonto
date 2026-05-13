package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.repositories.EscalaTrabalhoRepository;
import org.application.pontoaponto.services.exceptions.DatabaseException;
import org.application.pontoaponto.services.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;

@Service
public class EscalaTrabalhoService {

    private final EscalaTrabalhoRepository repository;

    public EscalaTrabalhoService(EscalaTrabalhoRepository repository) {
        this.repository = repository;
    }

    public org.springframework.data.domain.Page<EscalaTrabalho> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public EscalaTrabalho findById(Long id) {
        Optional<EscalaTrabalho> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public EscalaTrabalho insert(EscalaTrabalho obj) {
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
    public EscalaTrabalho update(Long id, EscalaTrabalho obj) {
        try {
            EscalaTrabalho entity = repository.getReferenceById(id);
            updateData(entity, obj);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(EscalaTrabalho entity, EscalaTrabalho obj) {
        entity.setDescricao(obj.getDescricao());
        entity.setCargaHorariaMinutos(obj.getCargaHorariaMinutos());
        entity.setMinutosTolerancia(obj.getMinutosTolerancia());
    }
}
