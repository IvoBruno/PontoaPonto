package org.application.pontoaponto.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.application.pontoaponto.enums.StatusResumo;
import org.application.pontoaponto.enums.TipoDivergencia;
import java.io.Serializable;
import java.util.Objects;

@Entity
public class ResumoDiario implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Getter
   private Long id;
   @Getter @Setter
   @ManyToOne
   @JoinColumn(name = "cd_func", nullable = false)
   private Funcionario funcionario;
   @Getter
   private int minutosTrabalhados;
   @Getter @Setter
   private TipoDivergencia tipoDivergencia = TipoDivergencia.REGULAR;
   @Getter
   private int minutosDivergencia;
   @Getter @Setter
   private StatusResumo status = StatusResumo.PENDENTE;

   public ResumoDiario() {
   }

   public ResumoDiario(Funcionario funcionario, StatusResumo status, int minutosDivergencia, TipoDivergencia tipoDivergencia, int minutosTrabalhados) {
      this.funcionario = funcionario;
      this.status = status;
      this.minutosDivergencia = minutosDivergencia;
      this.tipoDivergencia = tipoDivergencia;
      this.minutosTrabalhados = minutosTrabalhados;
   }

   @Override
   public boolean equals(Object o) {
      if (o == null || getClass() != o.getClass()) return false;
      ResumoDiario that = (ResumoDiario) o;
      return Objects.equals(getId(), that.getId());
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(getId());
   }
}
