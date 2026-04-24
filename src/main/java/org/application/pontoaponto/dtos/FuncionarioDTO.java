package org.application.pontoaponto.dtos;

import org.application.pontoaponto.entities.Funcionario;

public record FuncionarioDTO(
        Long id,
        String nome,
        String matricula,
        EscalaTrabalhoDTO escalaTrabalho
) {
    public FuncionarioDTO(Funcionario entity) {
        this(
                entity.getId(),
                entity.getNome(),
                entity.getMatricula(),
                entity.getEscalaTrabalho() != null ? new EscalaTrabalhoDTO(entity.getEscalaTrabalho()) : null
        );
    }
}
