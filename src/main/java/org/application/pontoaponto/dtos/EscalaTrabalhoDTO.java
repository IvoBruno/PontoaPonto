package org.application.pontoaponto.dtos;

import org.application.pontoaponto.entities.EscalaTrabalho;

import java.time.LocalTime;

public record EscalaTrabalhoDTO(
        Long id,
        String descricao,
        LocalTime horaEntradaEsperada,
        LocalTime horaSaidaEsperada,
        int cargaHorariaMinutos,
        int minutosTolerancia
) {
    public EscalaTrabalhoDTO(EscalaTrabalho entity) {
        this(
                entity.getId(),
                entity.getDescricao(),
                entity.getHoraEntradaEsperada(),
                entity.getHoraSaidaEsperada(),
                entity.getCargaHorariaMinutos(),
                entity.getMinutosTolerancia()
        );
    }
}
