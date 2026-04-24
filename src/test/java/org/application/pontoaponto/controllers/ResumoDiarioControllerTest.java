package org.application.pontoaponto.controllers;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.entities.ResumoDiario;
import org.application.pontoaponto.enums.StatusResumo;
import org.application.pontoaponto.enums.TipoDivergencia;
import org.application.pontoaponto.services.ResumoDiarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ResumoDiarioController.class)
public class ResumoDiarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ResumoDiarioService service;

    private ResumoDiario resumo;
    private Funcionario funcionario;

    @BeforeEach
    void setUp() {
        EscalaTrabalho escala = new EscalaTrabalho("Escala 8h", LocalTime.of(8, 0), LocalTime.of(17, 0), 480, 10);
        funcionario = new Funcionario("João Silva", "MAT001", escala);
        resumo = new ResumoDiario(funcionario, LocalDate.now(), StatusResumo.PROCESSADO, 0, TipoDivergencia.REGULAR, 480);
    }

    @Test
    void processarShouldReturnResumoDTO() throws Exception {
        LocalDate data = LocalDate.now();
        Mockito.when(service.gerarResumoDiario(Mockito.anyLong(), Mockito.any(LocalDate.class))).thenReturn(resumo);

        mockMvc.perform(post("/resumos-diarios/processar/1/" + data)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.minutosTrabalhados").value(480))
                .andExpect(jsonPath("$.status").value("PROCESSADO"));
    }
}
