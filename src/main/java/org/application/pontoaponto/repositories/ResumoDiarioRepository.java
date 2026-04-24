package org.application.pontoaponto.repositories;

import org.application.pontoaponto.entities.ResumoDiario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResumoDiarioRepository extends JpaRepository<ResumoDiario, Long> {
}
