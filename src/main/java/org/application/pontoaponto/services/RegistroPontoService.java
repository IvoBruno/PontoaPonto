package org.application.pontoaponto.services;

import org.application.pontoaponto.dtos.RegistroPontoDTO;
import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.repositories.FuncionarioRepository;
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
    private final FuncionarioRepository funcionarioRepository;

    public RegistroPontoService(RegistroPontoRepository repository, FuncionarioRepository funcionarioRepository) {
        this.repository = repository;
        this.funcionarioRepository = funcionarioRepository;
    }

    public org.springframework.data.domain.Page<RegistroPonto> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public RegistroPonto findById(Long id) {
        Optional<RegistroPonto> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public RegistroPonto insert(RegistroPontoDTO dto) {
        RegistroPonto entity = fromDTO(dto);
        return repository.save(entity);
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
    public RegistroPonto update(Long id, RegistroPontoDTO dto) {
        try {
            RegistroPonto entity = repository.getReferenceById(id);
            updateData(entity, dto);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(RegistroPonto entity, RegistroPontoDTO dto) {
        if (dto.funcionario() != null && dto.funcionario().id() != null) {
            entity.setFuncionario(funcionarioRepository.getReferenceById(dto.funcionario().id()));
        }
        entity.setTipoRegistro(dto.tipoRegistro());
        if (dto.dataHora() != null) {
            entity.setDataHora(dto.dataHora());
        }
    }

    private RegistroPonto fromDTO(RegistroPontoDTO dto) {
        RegistroPonto entity = new RegistroPonto();
        if (dto.funcionario() != null && dto.funcionario().id() != null) {
            entity.setFuncionario(funcionarioRepository.getReferenceById(dto.funcionario().id()));
        }
        entity.setTipoRegistro(dto.tipoRegistro());
        if (dto.dataHora() != null) {
            entity.setDataHora(dto.dataHora());
        } else {
            entity.setDataHora(java.time.LocalDateTime.now());
        }
        return entity;
    }
}
