/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.oficina;

import com.smartdroides.almoxarifado.Almoxarifado;
import com.smartdroides.almoxarifado.Insumo;
import com.smartdroides.androides.Android;
import com.smartdroides.androides.Android.Atividade;
import com.smartdroides.androides.Falcao;
import com.smartdroides.androides.FalcaoOrbital;
import com.smartdroides.androides.Holo;
import com.smartdroides.androides.Nautilus;
import com.smartdroides.androides.Sentinela;
import com.smartdroides.androides.Tita;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author matt
 */
public class Oficina {

    public enum ModeloAndroid {
        FALCAO,
        FALCAO_ORBITAL,
        HOLO,
        NAUTILUS,
        SENTINELA,
        TITA
    }

    private List<Android> listaAndroides = new ArrayList<>();
    private Almoxarifado almoxarifado = new Almoxarifado();

    public Oficina() {

    }

    // gerenciamento de androides da ofc
    public void cadastrarAndroid(ModeloAndroid modelo, String nome) {

        Android novo = switch (modelo) {
            case FALCAO ->
                new Falcao(nome);
            case FALCAO_ORBITAL ->
                new FalcaoOrbital(nome);
            case HOLO ->
                new Holo(nome);
            case NAUTILUS ->
                new Nautilus(nome);
            case SENTINELA ->
                new Sentinela(nome);
            case TITA ->
                new Tita(nome);
        };

        if (listaAndroides.contains(novo)) {
            System.out.println("ERRO: Android já existente.");
            return;
        }

        listaAndroides.add(novo);
    }

    public int listarAndroides() {
        if (listaAndroides.isEmpty()) {
            System.out.println("ERRO: Frota vazia. Nao há androides cadastrados.");
            return 0;
        }

        int i = 1;
        for (Android a : listaAndroides) {
            System.out.println(1 + ". " + a); // fazer func pra retornar nome
        }
        return listaAndroides.size();
    }

    public void removerAndroid(int index) {
        listaAndroides.remove(index);
    }

    // exibicoes
    public void exibirInformacoes(int index) {
        listaAndroides.get(index).exibirInformacoes();
    }

    public void exibirEstadoAtual(int index) {
        listaAndroides.get(index).exibirEstadoAtual();
    }

    // atividades androides
    public void processarAtividadeAndroid(int index, Atividade atividade) {
        processarAtividadeAndroid(index, atividade, null);
    }

    public void processarAtividadeAndroid(int index, Atividade atividade, Insumo insumo) {
        Android android = listaAndroides.get(index);

        switch (atividade) {
            case TREINAR -> {
                try {
                    android.treinarNoCircuito();
                    // passagem do tempo ?
                } catch (IllegalStateException e) {

                }
            }
            case MAPEAR -> {
                android.mapearSetor();
            }
            case DIAGNOSTICAR -> {
                android.executarDiagnostico();
            }
            case DISPUTAR -> {
                android.disputarCompeticao();
            }
            case CARREGAR -> {
                android.carregar();
            }
            case LUBRIFICAR -> {
                if (insumo == null) {
                    System.out.println("ERRO: É necessário informar um insumo para lubrificar.");
                    return;
                }
                android.lubrificar(insumo);
            }
            case ESPECIAL ->
                android.executarEspecial();
        }
    }

    // acoes da oficina
    public void reporAlmoxarifado(){};

    public void exibirEstoqueAlmoxarifado(){};

    public void exibirEstatisticas(){};

    public void exportarEstatisticas(){};

    public void importarAndroides(){};

    public void exportarAndroides(){};
}
