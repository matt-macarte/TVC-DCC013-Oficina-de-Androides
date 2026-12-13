package com.smartdroides.almoxarifado;

public enum Insumo {

    OLEO_SINTETICO(20),
    OLEO_AVIACAO(35),
    LUBRIFICANTE_GRAFITE(20),
    OLEO_SILICONE(35),
    GRAXA_LITIO(20),
    GRAXA_ALTA_PRESSAO(35),
    KIT_MANUTENCAO(50);

    private final int aumentoLubrificacao;

    Insumo(int aumentoLubrificacao) {
        this.aumentoLubrificacao = aumentoLubrificacao;
    }

    public int getAumentoLubrificacao() {
        return aumentoLubrificacao;
    }
}
