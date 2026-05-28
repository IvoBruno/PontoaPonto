package org.application.pontoaponto.projections;

import java.time.LocalDate;

public interface DivergenciaHojeProjection {
    String getNome();
    LocalDate getData();
    Integer getMinutosDivergencia();
}
