package org.application.pontoaponto.repositories;

import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.entities.ResumoDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.Optional;

@Repository
public interface ResumoDiarioRepository extends JpaRepository<ResumoDiario, Long> {
    Optional<ResumoDiario> findByFuncionarioAndData(Funcionario funcionario, LocalDate data);
}
