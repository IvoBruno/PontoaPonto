package org.application.pontoaponto.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.time.LocalTime;
import java.util.Objects;

@Entity
public class EscalaTrabalho implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Getter private Long id;
   @Getter @Setter private String descricao;
   @Getter @Setter private LocalTime horaEntradaEsperada;
   @Getter @Setter private LocalTime horaSaidaEsperada;
   @Getter @Setter private int cargaHorariaMinutos;
   @Getter @Setter private int minutosTolerancia;

   public EscalaTrabalho() {
   }

   public EscalaTrabalho(String descricao, LocalTime horaEntradaEsperada, LocalTime horaSaidaEsperada, int cargaHorariaMinutos, int minutosTolerancia) {
      this.descricao = descricao;
      this.horaEntradaEsperada = horaEntradaEsperada;
      this.horaSaidaEsperada = horaSaidaEsperada;
      this.cargaHorariaMinutos = cargaHorariaMinutos;
      this.minutosTolerancia = minutosTolerancia;
   }

   @Override
   public boolean equals(Object o) {
      if (o == null || getClass() != o.getClass()) return false;
      EscalaTrabalho that = (EscalaTrabalho) o;
      return Objects.equals(getId(), that.getId());
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(getId());
   }
}
