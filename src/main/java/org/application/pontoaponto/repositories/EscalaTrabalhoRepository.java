package org.application.pontoaponto.repositories;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EscalaTrabalhoRepository extends JpaRepository<EscalaTrabalho, Long> {
}
