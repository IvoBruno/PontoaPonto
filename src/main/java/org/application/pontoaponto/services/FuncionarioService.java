package org.application.pontoaponto.services;

import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.repositories.FuncionarioRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

@Service
public class FuncionarioService {

    private final FuncionarioRepository repository;

    public FuncionarioService(FuncionarioRepository repository) {
        this.repository = repository;
    }

    public org.springframework.data.domain.Page<Funcionario> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public Optional<Funcionario> findById(Long id) {
        return repository.findById(id);
    }

    @Transactional
    public Funcionario insert(Funcionario obj) {
        return repository.save(obj);
    }

    @Transactional
    public void delete(Long id) {
        repository.deleteById(id);
    }

    @Transactional
    public Funcionario update(Long id, Funcionario obj) {
        Funcionario entity = repository.getReferenceById(id);
        updateData(entity, obj);
        return repository.save(entity);
    }

    private void updateData(Funcionario entity, Funcionario obj) {
        entity.setNome(obj.getNome());
        entity.setMatricula(obj.getMatricula());
        entity.setEscalaTrabalho(obj.getEscalaTrabalho());
    }
}
