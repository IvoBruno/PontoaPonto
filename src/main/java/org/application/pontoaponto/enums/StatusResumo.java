package org.application.pontoaponto.enums;

public enum StatusResumo {
   PENDENTE(1),
   APROVADO(2),
   REPROVADO(3),
   PROCESSADO(4);

   private int status;
   StatusResumo(int status) {
      this.status = status;
   }

   public int getStatus(){
      return status;
   }

   public static StatusResumo valueOf(int status) {
      for (StatusResumo statusResumo : values()) {
         if (statusResumo.status == status) {
            return statusResumo;
         }
      }
      throw new IllegalArgumentException("status inválido");
   }


}