package org.application.pontoaponto.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.services.FuncionarioService;
import org.application.pontoaponto.services.exceptions.ResourceNotFoundException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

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
        escala = new EscalaTrabalho("Escala 8h", 480, 10);
        funcionario = new Funcionario("João Silva", "MAT001", escala);
    }

    @Test
    void findAllShouldReturnList() throws Exception {
        Mockito.when(service.findAll(Mockito.any(org.springframework.data.domain.Pageable.class)))
                .thenReturn(new org.springframework.data.domain.PageImpl<>(List.of(funcionario)));

        mockMvc.perform(get("/funcionarios")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._embedded.funcionarioDTOList[0].nome").value("João Silva"))
                .andExpect(jsonPath("$._embedded.funcionarioDTOList[0].matricula").value("MAT001"));
    }

    @Test
    void findByIdShouldReturnFuncionarioWhenIdExists() throws Exception {
        Mockito.when(service.findById(1L)).thenReturn(funcionario);

        mockMvc.perform(get("/funcionarios/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("João Silva"));
    }

    @Test
    void findByIdShouldReturnNotFoundWhenIdDoesNotExist() throws Exception {
        Mockito.when(service.findById(2L)).thenThrow(new ResourceNotFoundException(2L));

        mockMvc.perform(get("/funcionarios/2")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.title").value("Resource Not Found"))
                .andExpect(jsonPath("$.detail").value("Resource not found. Id 2"));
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

    @Test
    void findNomeByIdShouldReturnNameWhenIdExists() throws Exception {
        Mockito.when(service.findNomeById(1L)).thenReturn("João Silva");

        mockMvc.perform(get("/funcionarios/search-name/1")
                .accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(content().string("João Silva"));
    }
}
