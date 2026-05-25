package org.application.pontoaponto.services;

import org.application.pontoaponto.dtos.ResumoDiarioDTO;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.enums.StatusResumo;
import org.application.pontoaponto.enums.TipoDivergencia;
import org.application.pontoaponto.enums.TipoRegistro;
import org.application.pontoaponto.repositories.FuncionarioRepository;
import org.application.pontoaponto.repositories.RegistroPontoRepository;
import org.application.pontoaponto.repositories.ResumoDiarioRepository;
import org.application.pontoaponto.services.exceptions.DatabaseException;
import org.application.pontoaponto.services.exceptions.ResourceNotFoundException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import jakarta.persistence.EntityNotFoundException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class ResumoDiarioService {

    private final ResumoDiarioRepository repository;
    private final FuncionarioRepository funcionarioRepository;
    private final RegistroPontoRepository registroPontoRepository;

    public ResumoDiarioService(ResumoDiarioRepository repository,
                               FuncionarioRepository funcionarioRepository,
                               RegistroPontoRepository registroPontoRepository) {
        this.repository = repository;
        this.funcionarioRepository = funcionarioRepository;
        this.registroPontoRepository = registroPontoRepository;
    }

    public org.springframework.data.domain.Page<ResumoDiario> findAll(org.springframework.data.domain.Pageable pageable) {
        return repository.findAll(pageable);
    }

    public ResumoDiario findById(Long id) {
        Optional<ResumoDiario> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    @Transactional
    public ResumoDiario insert(ResumoDiarioDTO dto) {
        ResumoDiario entity = fromDTO(dto);
        return repository.save(entity);
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new ResourceNotFoundException(id);
        }
        try {
            repository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }
    }

    @Transactional
    public ResumoDiario update(Long id, ResumoDiarioDTO dto) {
        try {
            ResumoDiario entity = repository.getReferenceById(id);
            updateData(entity, dto);
            return repository.save(entity);
        } catch (EntityNotFoundException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    @Transactional
    public ResumoDiario gerarResumoDiario(Long funcionarioId, LocalDate data) {
        Funcionario funcionario = funcionarioRepository.findById(funcionarioId)
                .orElseThrow(() -> new ResourceNotFoundException(funcionarioId));

        LocalDateTime inicioDia = data.atStartOfDay();
        LocalDateTime fimDia = data.atTime(LocalTime.MAX);

        List<RegistroPonto> registros = registroPontoRepository
                .findByFuncionarioAndDataHoraBetweenOrderByDataHoraAsc(funcionario, inicioDia, fimDia);

        int minutosTrabalhados = calcularMinutosTrabalhados(registros);
        int cargaHorariaEsperada = funcionario.getEscalaTrabalho().getCargaHorariaMinutos();
        int minutosDivergencia = minutosTrabalhados - cargaHorariaEsperada;

        TipoDivergencia tipoDivergencia = determinarTipoDivergencia(minutosDivergencia, registros.isEmpty());

        ResumoDiario resumo = repository.findByFuncionarioAndData(funcionario, data)
                .orElse(new ResumoDiario());

        resumo.setFuncionario(funcionario);
        resumo.setData(data);
        resumo.setMinutosTrabalhados(minutosTrabalhados);
        resumo.setMinutosDivergencia(minutosDivergencia);
        resumo.setTipoDivergencia(tipoDivergencia);
        resumo.setStatus(StatusResumo.PROCESSADO);

        return repository.save(resumo);
    }

    private int calcularMinutosTrabalhados(List<RegistroPonto> registros) {
        long totalMinutos = 0;
        LocalDateTime entrada = null;

        for (RegistroPonto reg : registros) {
            if (reg.getTipoRegistro() == TipoRegistro.ENTRADA || reg.getTipoRegistro() == TipoRegistro.RETORNO_PAUSA) {
                entrada = reg.getDataHora();
            } else if (entrada != null && (reg.getTipoRegistro() == TipoRegistro.SAIDA || reg.getTipoRegistro() == TipoRegistro.SAIDA_PAUSA)) {
                totalMinutos += Duration.between(entrada, reg.getDataHora()).toMinutes();
                entrada = null;
            }
        }

        return (int) totalMinutos;
    }

    private TipoDivergencia determinarTipoDivergencia(int minutosDivergencia, boolean semRegistros) {
        if (semRegistros) {
            return TipoDivergencia.FALTA_INJUSTIFICADA;
        }
        if (minutosDivergencia > 0) {
            return TipoDivergencia.HORA_EXTRA;
        } else if (minutosDivergencia < 0) {
            return TipoDivergencia.ATRASO; // Could also be SAIDA_ANTECIPADA, keeping it simple for now
        }
        return TipoDivergencia.REGULAR;
    }

    private void updateData(ResumoDiario entity, ResumoDiarioDTO dto) {
        if (dto.funcionario() != null && dto.funcionario().id() != null) {
            entity.setFuncionario(funcionarioRepository.getReferenceById(dto.funcionario().id()));
        }
        entity.setData(dto.data());
        entity.setMinutosTrabalhados(dto.minutosTrabalhados());
        entity.setTipoDivergencia(dto.tipoDivergencia());
        entity.setMinutosDivergencia(dto.minutosDivergencia());
        entity.setStatus(dto.status());
    }

    private ResumoDiario fromDTO(ResumoDiarioDTO dto) {
        ResumoDiario entity = new ResumoDiario();
        if (dto.funcionario() != null && dto.funcionario().id() != null) {
            entity.setFuncionario(funcionarioRepository.getReferenceById(dto.funcionario().id()));
        }
        entity.setData(dto.data());
        entity.setMinutosTrabalhados(dto.minutosTrabalhados());
        entity.setTipoDivergencia(dto.tipoDivergencia());
        entity.setMinutosDivergencia(dto.minutosDivergencia());
        entity.setStatus(dto.status());
        return entity;
    }
}
