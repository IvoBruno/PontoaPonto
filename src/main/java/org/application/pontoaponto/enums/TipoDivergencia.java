package org.application.pontoaponto.enums;

public enum TipoDivergencia {
   REGULAR(0),
   HORA_EXTRA(1),
   ATRASO(2),
   SAIDA_ANTECIPADA(3),
   FALTA_INJUSTIFICADA(4),
   FALTA_JUSTIFICADA(5),
   INCONSISTENCIA(6);

   private final int valor;
    TipoDivergencia(int valor) {
        this.valor = valor;
    }
    public int getValor() {
       return valor;
    }

    public static TipoDivergencia fromValor(int valor) {
       for (TipoDivergencia tipo : TipoDivergencia.values()) {
          if (tipo.getValor() == valor) {
             return tipo;
          }
       }
       throw new IllegalArgumentException("código de divergencia inválido");
    }
}
