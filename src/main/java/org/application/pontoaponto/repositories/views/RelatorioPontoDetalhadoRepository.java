package org.application.pontoaponto.repositories.views;

import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.projections.RelatorioPontoDetalhadoProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RelatorioPontoDetalhadoRepository extends JpaRepository<ResumoDiario, Long> {

    @Query(value = "SELECT * FROM vw_relatorio_ponto_detalhado", nativeQuery = true)
    List<RelatorioPontoDetalhadoProjection> findAllNative();
}
