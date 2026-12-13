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

/**
 *
 * @author matt
 */
public class Sentinela extends Android {
    public Sentinela(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {

        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade, setModificadores(), INSUMOS_COMP);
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
        mapa.put(Atividade.DIAGNOSTICAR, diagnosticar);

        return mapa;
    }

    private static final Set<Insumo> INSUMOS_COMP = EnumSet.of(
            Insumo.OLEO_SILICONE,
            Insumo.LUBRIFICANTE_GRAFITE,
            Insumo.KIT_MANUTENCAO
    );

    @Override
    protected void subirNivel() {
        super.mudarAtributo(Android.Atributo.LUBRIFICACAO, 5);
    }
}
