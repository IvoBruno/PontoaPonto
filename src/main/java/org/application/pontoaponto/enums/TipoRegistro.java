package org.application.pontoaponto.enums;

public enum TipoRegistro {
    ENTRADA(1),
    SAIDA_PAUSA(2),
    RETORNO_PAUSA(3),
    SAIDA(4);

    private final int codigo;

    TipoRegistro(int codigo) {
        this.codigo = codigo;
    }

    public int getCodigo() {
        return codigo;
    }

    public static TipoRegistro fromCodigo(int codigo) {
        for (TipoRegistro tipo : TipoRegistro.values()) {
            if (tipo.codigo == codigo) {
                return tipo;
            }
        }
        throw new IllegalArgumentException("Código de registro inválido: " + codigo);
    }
}
