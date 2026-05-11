package org.application.pontoaponto.dtos;

import org.application.pontoaponto.entities.EscalaTrabalho;

public record EscalaTrabalhoDTO(
        Long id,
        String descricao,
        int cargaHorariaMinutos,
        int minutosTolerancia
) {
    public EscalaTrabalhoDTO(EscalaTrabalho entity) {
        this(
                entity.getId(),
                entity.getDescricao(),
                entity.getCargaHorariaMinutos(),
                entity.getMinutosTolerancia()
        );
    }
}
