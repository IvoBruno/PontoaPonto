package org.application.pontoaponto.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.application.pontoaponto.enums.StatusResumo;
import org.application.pontoaponto.enums.TipoDivergencia;
import java.io.Serializable;
import java.time.LocalDate;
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
   @Getter @Setter
   private LocalDate data;
   @Getter @Setter
   private int minutosTrabalhados;
   @Getter
   @Column(columnDefinition = "integer default 0")
   private TipoDivergencia tipoDivergencia = TipoDivergencia.REGULAR;
   @Getter
   private int minutosDivergencia;
   @Getter @Setter
   private StatusResumo status = StatusResumo.PENDENTE;

   public ResumoDiario() {
   }

   public ResumoDiario(Funcionario funcionario, LocalDate data, StatusResumo status, int minutosDivergencia, TipoDivergencia tipoDivergencia, int minutosTrabalhados) {
      this.funcionario = funcionario;
      this.data = data;
      this.status = status;
      this.tipoDivergencia = tipoDivergencia;
      this.setMinutosDivergencia(minutosDivergencia);
      this.minutosTrabalhados = minutosTrabalhados;
   }

   public void setTipoDivergencia(TipoDivergencia tipoDivergencia) {
      this.tipoDivergencia = tipoDivergencia;
      if (tipoDivergencia == TipoDivergencia.FALTA_JUSTIFICADA) {
         this.minutosDivergencia = 0;
      }
   }

   public void setMinutosDivergencia(int minutosDivergencia) {
      if (this.tipoDivergencia == TipoDivergencia.FALTA_JUSTIFICADA) {
         this.minutosDivergencia = 0;
      } else {
         this.minutosDivergencia = minutosDivergencia;
      }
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
