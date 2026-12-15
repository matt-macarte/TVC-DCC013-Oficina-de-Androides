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
import com.smartdroides.habilidades.Holografico;

/**
 *
 * @author matt
 */
public class Holo extends Android implements Holografico {

    public Holo(String nome) {
        super(nome, setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    public Holo(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        super(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade,
                setModificadores(), setDesgasteTempo(), setInsumosCompativeis());
    }

    private static Map<Atividade, Map<Atributo, Integer>> setModificadores() {
        Map<Atividade, Map<Atributo, Integer>> mapa = new HashMap<>();

        Map<Atributo, Integer> treinar = new HashMap<>();
        treinar.put(Atributo.EXPERIENCIA, 35);
        treinar.put(Atributo.BATERIA, -25);
        treinar.put(Atributo.LUBRIFICACAO, -10);
        mapa.put(Atividade.TREINAR, treinar);

        Map<Atributo, Integer> mapear = new HashMap<>();
        mapear.put(Atributo.EXPERIENCIA, 20);
        mapear.put(Atributo.BATERIA, -20);
        mapear.put(Atributo.LUBRIFICACAO, -5);
        mapear.put(Atributo.ESTABILIDADE, 10);
        mapa.put(Atividade.MAPEAR, mapear);

        Map<Atributo, Integer> diagnosticar = new HashMap<>();
        diagnosticar.put(Atributo.ESTABILIDADE, 35);
        diagnosticar.put(Atributo.BATERIA, -10);
        diagnosticar.put(Atributo.LUBRIFICACAO, -5);
        mapa.put(Atividade.DIAGNOSTICAR, diagnosticar);

        Map<Atributo, Integer> disputar = new HashMap<>();
        disputar.put(Atributo.EXPERIENCIA, 55);
        disputar.put(Atributo.BATERIA, -35);
        disputar.put(Atributo.LUBRIFICACAO, -15);
        disputar.put(Atributo.ESTABILIDADE, 15);
        mapa.put(Atividade.DISPUTAR, disputar);

        Map<Atributo, Integer> carregar = new HashMap<>();
        carregar.put(Atributo.BATERIA, 40);
        mapa.put(Atividade.CARREGAR, carregar);

        return mapa;
    }

    protected static Map<Atributo, Integer> setDesgasteTempo() {
        Map<Atributo, Integer> desgaste = new HashMap<>();
        desgaste.put(Atributo.BATERIA, -8);
        desgaste.put(Atributo.LUBRIFICACAO, -2);
        desgaste.put(Atributo.ESTABILIDADE, -3);

        return desgaste;
    }

    protected static Set<Insumo> setInsumosCompativeis() {
        Set<Insumo> INSUMOS_COMP = EnumSet.of(
                Insumo.OLEO_SILICONE,
                Insumo.LUBRIFICANTE_GRAFITE,
                Insumo.KIT_MANUTENCAO
        );
        return INSUMOS_COMP;
    }

    @Override
    protected void subirNivel() {
        super.mudarAtributo(Android.Atributo.ESTABILIDADE, 5);
    }

    @Override
    public void projetarHolograma() {
        if (getAtributo(Atributo.INTEGRIDADE) != 0) {
            mudarAtributo(Atributo.ESTABILIDADE, 10);
            podeCarregar = true;
            System.out.println(getNome() + "projetou holograma");
        } else {
            throw new IllegalStateException("ERRO: Androide desativado");
        }
    }
}
