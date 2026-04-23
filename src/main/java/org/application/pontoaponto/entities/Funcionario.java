package org.application.pontoaponto.entities;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
import java.util.Objects;

@Entity
public class Funcionario implements Serializable {
   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   @Getter private Long id;
   @Getter @Setter private String nome;
   @Column(unique = true)
   @Getter @Setter private String matricula;
   @ManyToOne
   @JoinColumn(name = "cod_escala", nullable = false)
   @Getter @Setter private EscalaTrabalho escalaTrabalho;

   public Funcionario() {
   }

   public Funcionario(String nome, String matricula, EscalaTrabalho escalaTrabalho) {
      this.nome = nome;
      this.matricula = matricula;
      this.escalaTrabalho = escalaTrabalho;
   }

   @Override
   public boolean equals(Object o) {
      if (o == null || getClass() != o.getClass()) return false;
      Funcionario that = (Funcionario) o;
      return Objects.equals(getId(), that.getId());
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(getId());
   }
}
