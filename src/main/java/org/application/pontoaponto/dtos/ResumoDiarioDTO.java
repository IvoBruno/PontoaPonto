package org.application.pontoaponto.dtos;

import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.enums.StatusResumo;
import org.application.pontoaponto.enums.TipoDivergencia;

import java.time.LocalDate;

public record ResumoDiarioDTO(
        Long id,
        FuncionarioDTO funcionario,
        LocalDate data,
        int minutosTrabalhados,
        TipoDivergencia tipoDivergencia,
        int minutosDivergencia,
        StatusResumo status
) {
    public ResumoDiarioDTO(ResumoDiario entity) {
        this(
                entity.getId(),
                entity.getFuncionario() != null ? new FuncionarioDTO(entity.getFuncionario()) : null,
                entity.getData(),
                entity.getMinutosTrabalhados(),
                entity.getTipoDivergencia(),
                entity.getMinutosDivergencia(),
                entity.getStatus()
        );
    }
}
