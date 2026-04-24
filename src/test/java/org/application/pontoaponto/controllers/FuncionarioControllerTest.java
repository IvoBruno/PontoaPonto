package org.application.pontoaponto.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.services.FuncionarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(FuncionarioController.class)
public class FuncionarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private FuncionarioService service;

    @Autowired
    private ObjectMapper objectMapper;

    private Funcionario funcionario;
    private EscalaTrabalho escala;

    @BeforeEach
    void setUp() {
        escala = new EscalaTrabalho("Escala 8h", LocalTime.of(8, 0), LocalTime.of(17, 0), 480, 10);
        funcionario = new Funcionario("João Silva", "MAT001", escala);
        // Using reflection or assuming ID is set for tests if needed, 
        // but service mocks usually handle this.
    }

    @Test
    void findAllShouldReturnList() throws Exception {
        Mockito.when(service.findAll()).thenReturn(List.of(funcionario));

        mockMvc.perform(get("/funcionarios")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].nome").value("João Silva"))
                .andExpect(jsonPath("$[0].matricula").value("MAT001"));
    }

    @Test
    void findByIdShouldReturnFuncionarioWhenIdExists() throws Exception {
        Mockito.when(service.findById(1L)).thenReturn(Optional.of(funcionario));

        mockMvc.perform(get("/funcionarios/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva"));
    }

    @Test
    void findByIdShouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Mockito.when(service.findById(2L)).thenReturn(Optional.empty());

        mockMvc.perform(get("/funcionarios/2")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());
    }

    @Test
    void insertShouldReturnCreated() throws Exception {
        Mockito.when(service.insert(Mockito.any())).thenReturn(funcionario);

        String json = objectMapper.writeValueAsString(funcionario);

        mockMvc.perform(post("/funcionarios")
                .content(json)
                .contentType(MediaType.APPLICATION_JSON)
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.nome").value("João Silva"));
    }
}
