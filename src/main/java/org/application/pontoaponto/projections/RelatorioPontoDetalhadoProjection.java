package org.application.pontoaponto.projections;

import java.time.LocalDate;

public interface RelatorioPontoDetalhadoProjection {
    String getNome();
    String getMatricula();
    String getEscala();
    LocalDate getData();
    Integer getMinutosTrabalhados();
    Integer getMinutosDivergencia();
    String getSituacao();
}
