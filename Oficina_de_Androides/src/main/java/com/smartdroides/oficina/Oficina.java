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

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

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
    private int logAndroides = 0;
    private Map<String, Integer> listaAndroidesPorModelo = new HashMap<>();
    private int qtAndroidesDesativados = 0;
    private int qtAndroidesAtivos = 0;
    private Android androidMaiorNivel;
    private Android androidMenorNivel;

    private int tempo = 0;
    private int turno = 0;

    public Oficina() {

        // popular lista androides por modelo
        atualizarEstatisticas();
    }

    private void passarTempo() {
        tempo++;
        if (tempo / 5 > 0) {
            turno += tempo / 5;
            tempo -= 5;
        }
    }

    public void atualizarEstatisticas() {
        quantificarModelos();
        quantificarAndroidesAtivos();
        minMaxNiveis();
    }

    private void minMaxNiveis() {
        int min = 0;
        int max = 0;
        for (Android a : listaAndroides) {
            if (a.getNivel() > max) {
                max = a.getNivel();
                androidMaiorNivel = a;
            } else if (a.getNivel() < min) {
                androidMenorNivel = a;
                min = a.getNivel();
            }
        }
    }

    private void quantificarAndroidesAtivos() {
        qtAndroidesAtivos = 0;
        qtAndroidesDesativados = 0;

        for (Android a : listaAndroides) {
            if (a.estaAtivo()) {
                qtAndroidesAtivos += 1;
            } else {
                qtAndroidesDesativados += 1;
            }
        }
    }

    private void quantificarModelos() {

        for (ModeloAndroid modelo : ModeloAndroid.values()) {
            listaAndroidesPorModelo.put(modelo.name(), 0);
        }

        for (Android a : listaAndroides) {
            String modeloDoAndroide = a.getClass().getSimpleName();

            int quantidadeAtual = listaAndroidesPorModelo.getOrDefault(modeloDoAndroide, 0);

            listaAndroidesPorModelo.put(modeloDoAndroide, quantidadeAtual + 1);
        }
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
        logAndroides++;
    }

    public int listarAndroides() {
        if (listaAndroides.isEmpty()) {
            System.out.println("ERRO: Frota vazia. Nao há androides cadastrados.");
            return 0;
        }

        int i = 1;
        for (Android a : listaAndroides) {
            System.out.println(i + ". " + a); // fazer func pra retornar nome
            i++;
        }
        return listaAndroides.size();
    }

    private void exibirAndroidesPorModelo() {
        System.out.println("Quantidade de androides de cada modelo cadastrados:");

        for (ModeloAndroid modelo : ModeloAndroid.values()) {
            System.out.println(modelo + " = " + listaAndroidesPorModelo.get(modelo.name()));
        }

    }

    public void removerAndroid(int index) {
        listaAndroides.remove(index - 1);
    }

    // exibicoes
    public void exibirInformacoes(int index) {
        listaAndroides.get(index - 1).exibirInformacoes();
    }

    public void exibirEstadoAtual(int index) {
        listaAndroides.get(index - 1).exibirEstadoAtual();
    }

    // atividades androides
    public void processarAtividadeAndroid(int index, Atividade atividade) {
        processarAtividadeAndroid(index, atividade, null);
    }

    public void processarAtividadeAndroid(int index, Atividade atividade, Insumo insumo) {
        Android android = listaAndroides.get(index);

        switch (atividade) {
            case TREINAR -> {
                android.treinarNoCircuito();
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
                    throw new IllegalArgumentException("ERRO: É necessário informar um insumo para lubrificar.");
                }
                android.lubrificar(insumo);
            }
            case ESPECIAL ->
                android.executarEspecial();
        }
        passarTempo();
    }

    // acoes da oficina
    public void reporAlmoxarifado() {
        almoxarifado.repor();
    }

    public void exibirEstoqueAlmoxarifado() {
        almoxarifado.exibirEstoque();
    }

    public void exibirEstatisticas() {
        System.out.println("Quantidade total de androides criados: " + this.logAndroides);

        System.out.println("");

        this.exibirAndroidesPorModelo();

        System.out.println("");

        System.out.println("Android com maior nivel: " + this.androidMaiorNivel.getNome());
        System.out.println("Android com menor nivel: " + this.androidMenorNivel.getNome());

        System.out.println("");

        System.out.println("Quantidade de androides ativos: " + this.qtAndroidesAtivos);
        System.out.println("Quantidade de androides desativados: " + this.qtAndroidesDesativados);

        System.out.println("");

        almoxarifado.exibirEstoque();

    }

    public void exportarEstatisticas() {
    }

    public void importarAndroides() {
    }

    public void exportarAndroides() {
    }

}
