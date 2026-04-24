package org.application.pontoaponto.repositories;

import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.entities.RegistroPonto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RegistroPontoRepository extends JpaRepository<RegistroPonto, Long> {
    List<RegistroPonto> findByFuncionarioAndDataHoraBetweenOrderByDataHoraAsc(Funcionario funcionario, LocalDateTime start, LocalDateTime end);
}
