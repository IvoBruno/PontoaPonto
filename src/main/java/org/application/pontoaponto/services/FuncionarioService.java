package org.application.pontoaponto.services;

import org.application.pontoaponto.dtos.FuncionarioDTO;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.repositories.EscalaTrabalhoRepository;
import org.application.pontoaponto.repositories.FuncionarioRepository;
import org.application.pontoaponto.services.exceptions.DatabaseException;
import org.application.pontoaponto.services.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.util.Optional;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;
    private final EscalaTrabalhoRepository escalaTrabalhoRepository;

    public FuncionarioService(FuncionarioRepository repository, EscalaTrabalhoRepository escalaTrabalhoRepository) {
        this.repository = repository;
        this.escalaTrabalhoRepository = escalaTrabalhoRepository;
    }

    public org.springframework.data.domain.Page<Funcionario> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Funcionario findById(Long id) {
        Optional<Funcionario> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional(readOnly = true)
    public String findNomeById(Long id) {
        return repository.findNomeByIdNative(id);
    }

    @Transactional
    public Funcionario insert(FuncionarioDTO dto) {
        Funcionario entity = fromDTO(dto);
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
    public Funcionario update(Long id, FuncionarioDTO dto) {
        try {
            Funcionario entity = repository.getReferenceById(id);
            updateData(entity, dto);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(Funcionario entity, FuncionarioDTO dto) {
        entity.setNome(dto.nome());
        entity.setMatricula(dto.matricula());
        if (dto.escalaTrabalho() != null && dto.escalaTrabalho().id() != null) {
            entity.setEscalaTrabalho(escalaTrabalhoRepository.getReferenceById(dto.escalaTrabalho().id()));
        }
    }

    private Funcionario fromDTO(FuncionarioDTO dto) {
        Funcionario entity = new Funcionario();
        entity.setNome(dto.nome());
        entity.setMatricula(dto.matricula());
        if (dto.escalaTrabalho() != null && dto.escalaTrabalho().id() != null) {
            entity.setEscalaTrabalho(escalaTrabalhoRepository.getReferenceById(dto.escalaTrabalho().id()));
        }
        return entity;
    }
}
