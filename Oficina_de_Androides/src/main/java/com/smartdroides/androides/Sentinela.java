/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.androides;

import com.smartdroides.almoxarifado.Insumo;

import java.util.EnumSet;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import com.smartdroides.habilidades.Autodidata;

/**
 *
 * @author matt
 */
public class Sentinela extends Android {

    public Sentinela(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade,
                setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    public Sentinela(String nome) {
        super(nome, setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    private static Map<Atividade, Map<Atributo, Integer>> setModificadores() {
        Map<Atividade, Map<Atributo, Integer>> mapa = new HashMap<>();

        Map<Atributo, Integer> treinar = new HashMap<>();
        treinar.put(Atributo.EXPERIENCIA, 25);
        treinar.put(Atributo.BATERIA, -10);
        treinar.put(Atributo.LUBRIFICACAO, -10);
        mapa.put(Atividade.TREINAR, treinar);

        Map<Atributo, Integer> mapear = new HashMap<>();
        mapear.put(Atributo.EXPERIENCIA, 15);
        mapear.put(Atributo.BATERIA, -5);
        mapear.put(Atributo.LUBRIFICACAO, -5);
        mapear.put(Atributo.ESTABILIDADE, 5);
        mapa.put(Atividade.MAPEAR, mapear);

        Map<Atributo, Integer> diagnosticar = new HashMap<>();
        diagnosticar.put(Atributo.ESTABILIDADE, 15);
        diagnosticar.put(Atributo.BATERIA, -5);
        diagnosticar.put(Atributo.LUBRIFICACAO, -5);
        mapa.put(Atividade.DIAGNOSTICAR, diagnosticar);

        Map<Atributo, Integer> disputar = new HashMap<>();
        disputar.put(Atributo.EXPERIENCIA, 50);
        disputar.put(Atributo.BATERIA, -15);
        disputar.put(Atributo.LUBRIFICACAO, -15);
        disputar.put(Atributo.ESTABILIDADE, 5);
        mapa.put(Atividade.DISPUTAR, disputar);

        Map<Atributo, Integer> carregar = new HashMap<>();
        carregar.put(Atributo.BATERIA, 20);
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
                Insumo.OLEO_SINTETICO,
                Insumo.GRAXA_LITIO,
                Insumo.KIT_MANUTENCAO
        );
        return INSUMOS_COMP;
    }

    @Override
    protected void subirNivel() {
        super.mudarAtributo(Android.Atributo.LUBRIFICACAO, 5);
    }

}
