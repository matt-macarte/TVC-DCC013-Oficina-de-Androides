/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.androides;

import com.smartdroides.almoxarifado.Insumo;
import com.smartdroides.habilidades.Voador;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import com.smartdroides.habilidades.Autodidata;

/**
 *
 * @author matt
 */
public class FalcaoOrbital extends Android implements Voador, Autodidata {

    private int ultimaFaixaReforco = -1;

    public FalcaoOrbital(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade,
                setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    public FalcaoOrbital(String nome) {
        super(nome, setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    protected static Map<Atividade, Map<Atributo, Integer>> setModificadores() {
        Map<Atividade, Map<Atributo, Integer>> mapa = new HashMap<>();

        Map<Atributo, Integer> treinar = new HashMap<>();
        treinar.put(Atributo.EXPERIENCIA, 45);
        treinar.put(Atributo.BATERIA, -25);
        treinar.put(Atributo.LUBRIFICACAO, -15);
        mapa.put(Atividade.TREINAR, treinar);

        Map<Atributo, Integer> mapear = new HashMap<>();
        mapear.put(Atributo.EXPERIENCIA, 25);
        mapear.put(Atributo.BATERIA, -15);
        mapear.put(Atributo.LUBRIFICACAO, -10);
        mapear.put(Atributo.ESTABILIDADE, 5);
        mapa.put(Atividade.MAPEAR, mapear);

        Map<Atributo, Integer> diagnosticar = new HashMap<>();
        diagnosticar.put(Atributo.ESTABILIDADE, 20);
        diagnosticar.put(Atributo.BATERIA, -10);
        diagnosticar.put(Atributo.LUBRIFICACAO, -5);
        mapa.put(Atividade.DIAGNOSTICAR, diagnosticar);

        Map<Atributo, Integer> disputar = new HashMap<>();
        disputar.put(Atributo.EXPERIENCIA, 70);
        disputar.put(Atributo.BATERIA, -30);
        disputar.put(Atributo.LUBRIFICACAO, -20);
        disputar.put(Atributo.ESTABILIDADE, 10);
        mapa.put(Atividade.DIAGNOSTICAR, diagnosticar);

        Map<Atributo, Integer> carregar = new HashMap<>();
        carregar.put(Atributo.BATERIA, 30);
        mapa.put(Atividade.CARREGAR, carregar);

        return mapa;
    }

    protected static Map<Atributo, Integer> setDesgasteTempo() {
        Map<Atributo, Integer> desgaste = new HashMap<>();
        desgaste.put(Atributo.BATERIA, -5);
        desgaste.put(Atributo.LUBRIFICACAO, -4);
        desgaste.put(Atributo.ESTABILIDADE, -2);

        return desgaste;
    }

    protected static Set<Insumo> setInsumosCompativeis() {
        Set<Insumo> INSUMOS_COMP = EnumSet.of(
                Insumo.OLEO_AVIACAO,
                Insumo.LUBRIFICANTE_GRAFITE,
                Insumo.KIT_MANUTENCAO
        );
        return INSUMOS_COMP;
    }

    @Override
    protected void subirNivel() {
        super.mudarAtributo(Android.Atributo.BATERIA, 5);
    }

    @Override
    public void voar() {
        if (getAtributo(Atributo.INTEGRIDADE) != 0) {
            mudarAtributo(Atributo.ESTABILIDADE, 10);
            podeCarregar = true;
            System.out.println(getNome() + " voou com sucesso");
        } else {
            throw new IllegalStateException("ERRO: Androide desativado");
        }
    }

    @Override
    public void aprenderPorReforco() {
        if (getAtributo(Atributo.INTEGRIDADE) == 0) {
            throw new IllegalStateException("androide desativado");
        }

        int faixaAtual = getNivel() / 10;

        if (faixaAtual == ultimaFaixaReforco) {
            throw new IllegalStateException("ERRO: Aprendizado por reforço já utilizado nesta faixa de nível ("
                    + (faixaAtual * 10) + "–" + (faixaAtual * 10 + 9) + ").");
        }

        ultimaFaixaReforco = faixaAtual;
        podeCarregar = true;

        mudarAtributo(Atributo.EXPERIENCIA, 40);
    }
}
