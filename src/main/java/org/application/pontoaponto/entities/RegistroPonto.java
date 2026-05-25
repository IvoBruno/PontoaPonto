package org.application.pontoaponto.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.application.pontoaponto.enums.TipoRegistro;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

@Entity
public class RegistroPonto implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Getter
   private Long id;
   @Getter @Setter
   @ManyToOne
   @JoinColumn(name = "cod_func")
   private Funcionario funcionario;
   @Getter @Setter
   private LocalDateTime dataHora;
   @Getter @Setter
   private TipoRegistro  tipoRegistro;

   public RegistroPonto() {
   }

   public RegistroPonto(Funcionario funcionario, TipoRegistro tipoRegistro) {
      this.funcionario = funcionario;
      this.dataHora = LocalDateTime.now();
      this.tipoRegistro = tipoRegistro;
   }

   @Override
   public boolean equals(Object o) {
      if (o == null || getClass() != o.getClass()) return false;
      RegistroPonto that = (RegistroPonto) o;
      return Objects.equals(getId(), that.getId());
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(getId());
   }
}
