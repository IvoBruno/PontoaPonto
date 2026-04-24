package org.application.pontoaponto.dtos;

import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.enums.TipoRegistro;

import java.time.LocalDateTime;

public record RegistroPontoDTO(
        Long id,
        FuncionarioDTO funcionario,
        LocalDateTime dataHora,
        TipoRegistro tipoRegistro
) {
    public RegistroPontoDTO(RegistroPonto entity) {
        this(
                entity.getId(),
                entity.getFuncionario() != null ? new FuncionarioDTO(entity.getFuncionario()) : null,
                entity.getDataHora(),
                entity.getTipoRegistro()
        );
    }
}
