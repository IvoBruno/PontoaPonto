package org.application.pontoaponto.config;

import org.application.pontoaponto.entities.EscalaTrabalho;
import org.application.pontoaponto.entities.Funcionario;
import org.application.pontoaponto.entities.RegistroPonto;
import org.application.pontoaponto.enums.TipoRegistro;
import org.application.pontoaponto.repositories.EscalaTrabalhoRepository;
import org.application.pontoaponto.repositories.FuncionarioRepository;
import org.application.pontoaponto.repositories.RegistroPontoRepository;
import org.application.pontoaponto.services.ResumoDiarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Arrays;

@Configuration
@Profile("test")
public class TestConfig implements CommandLineRunner {

    @Autowired
    private EscalaTrabalhoRepository escalaTrabalhoRepository;

    @Autowired
    private FuncionarioRepository funcionarioRepository;

    @Autowired
    private RegistroPontoRepository registroPontoRepository;

    @Autowired
    private ResumoDiarioService resumoDiarioService;

    @Override
    public void run(String... args) throws Exception {

        // 1. Seed Escalas
        EscalaTrabalho e1 = new EscalaTrabalho("Escala Padrão 8h", LocalTime.of(8, 0), LocalTime.of(17, 0), 480, 10);
        EscalaTrabalho e2 = new EscalaTrabalho("Escala Reduzida 6h", LocalTime.of(9, 0), LocalTime.of(15, 0), 360, 5);
        escalaTrabalhoRepository.saveAll(Arrays.asList(e1, e2));

        // 2. Seed Funcionários
        Funcionario f1 = new Funcionario("João Silva", "MAT001", e1);
        Funcionario f2 = new Funcionario("Maria Souza", "MAT002", e1);
        Funcionario f3 = new Funcionario("Carlos Oliveira", "MAT003", e2);
        funcionarioRepository.saveAll(Arrays.asList(f1, f2, f3));

        // 3. Seed Registros de Ponto (João Silva - Dia Regular)
        LocalDate hoje = LocalDate.now();
        RegistroPonto r1 = new RegistroPonto(f1, TipoRegistro.ENTRADA);
        setField(r1, "dataHora", hoje.atTime(8, 0));
        
        RegistroPonto r2 = new RegistroPonto(f1, TipoRegistro.SAIDA_PAUSA);
        setField(r2, "dataHora", hoje.atTime(12, 0));
        
        RegistroPonto r3 = new RegistroPonto(f1, TipoRegistro.RETORNO_PAUSA);
        setField(r3, "dataHora", hoje.atTime(13, 0));
        
        RegistroPonto r4 = new RegistroPonto(f1, TipoRegistro.SAIDA);
        setField(r4, "dataHora", hoje.atTime(17, 0));

        // 4. Seed Registros de Ponto (Maria Souza - Hora Extra)
        RegistroPonto r5 = new RegistroPonto(f2, TipoRegistro.ENTRADA);
        setField(r5, "dataHora", hoje.atTime(7, 30));
        
        RegistroPonto r6 = new RegistroPonto(f2, TipoRegistro.SAIDA);
        setField(r6, "dataHora", hoje.atTime(17, 30));

        registroPontoRepository.saveAll(Arrays.asList(r1, r2, r3, r4, r5, r6));

        // 5. Trigger Resumo Calculation
        resumoDiarioService.gerarResumoDiario(f1.getId(), hoje);
        resumoDiarioService.gerarResumoDiario(f2.getId(), hoje);
        
        System.out.println("Database seeded successfully!");
    }

    // Helper to set private dataHora since it doesn't have a setter and is set to now() in constructor
    private void setField(Object target, String fieldName, Object value) throws Exception {
        java.lang.reflect.Field field = target.getClass().getDeclaredField(fieldName);
        field.setAccessible(true);
        field.set(target, value);
    }
}
