/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.oficina;

import com.smartdroides.almoxarifado.Insumo;
import com.smartdroides.androides.Android.Atividade;
import com.smartdroides.oficina.Oficina.ModeloAndroid;
import java.util.Scanner;

/**
 *
 * @author janin
 */
public class MenuConsole {

    private final Oficina oficina;
    private final Scanner leitor;

    public MenuConsole(Oficina oficina) {
        this.oficina = oficina;
        this.leitor = new Scanner(System.in);
    }

    private int lerInt(int limite) {
        int valor = -1;
        valor = leitor.nextInt();

        while (!leitor.hasNextInt() || valor < 1 || valor > limite) {
            System.out.print("Digite um número válido: ");
            leitor.next();
            valor = leitor.nextInt();
        }

        leitor.close();

        return valor;
    }

    private String lerString() {
        return leitor.nextLine();
    }

    public void iniciar() {
        exibirOpcoes();
        System.out.println("\nDigite uma opção: ");
        processarEscolhaMenu(lerInt(18));
    }

    private void exibirOpcoes() {
        System.out.println("\n===== OFICINA DE ANDROIDES =====");
        System.out.println("1  - Cadastrar Androide");
        System.out.println("2  - Listar Androides Cadastrados");
        System.out.println("3  - Remover Androide");
        System.out.println("4  - Exibir Informações do Androide");
        System.out.println("5  - Exibir Estado Atual do Androide");
        System.out.println("6  - Treinar no Circuito");
        System.out.println("7  - Mapear Setor");
        System.out.println("8  - Executar Diagnóstico");
        System.out.println("9  - Lubrificar");
        System.out.println("10 - Recarregar");
        System.out.println("11 - Disputar Competição de Robótica");
        System.out.println("12 - Usar Habilidade Especial");
        System.out.println("13 - Repor Almoxarifado");
        System.out.println("14 - Exibir Estatísticas");
        System.out.println("15 - Exportar Estatísticas (CSV)");
        System.out.println("16 - Importar Androides (CSV)");
        System.out.println("17 - Exportar Androides (CSV)");
        System.out.println("18 - Encerrar Sistema");
    }

    private void exibirModelos() {
        System.out.println("\nMODELOS DE ANDROID DISPONIVEIS:");
        int i = 0;
        for (ModeloAndroid m : ModeloAndroid.values()) {
            System.out.println(i + ". " + m);
            i++;
        }
    }

    private ModeloAndroid processarEscolhaModelo(int opcao) {
        int i = 0;
        
        for (ModeloAndroid m : ModeloAndroid.values()) {
            if (i == opcao - 1) {
                return m;
            }
            i++;
        }
        
        throw new IndexOutOfBoundsException("Opçao inválida");

    }

    private int escolherAndroidDaOficina() {
        int qt = oficina.listarAndroides();
        if (qt == 0) {
            throw new IllegalArgumentException("Nao há androides para escolher.");
        }
        System.out.println("\nEscolha um android cadastrado: ");

        return lerInt(qt);
    }
    
    private void exibirInsumos(){
        System.out.println("\nESCOLHA UM INSUMO \n(sujeito a disponibilidade no estoque):");
        int i = 0;
        for (Insumo m : Insumo.values()) {
            System.out.println(i + ". " + m);
            i++;
        }
    }

    private Insumo escolherInsumo() {
        exibirInsumos();
        int opcao = lerInt(7);
        
        int i = 0;
        
        for (Insumo m : Insumo.values()) {
            if (i == opcao - 1) {
                return m;
            }
            i++;
        }
        
        throw new IndexOutOfBoundsException("Opçao inválida");

        
    }

    private void processarEscolhaMenu(int escolha) {

        switch (escolha) {

            case 1 -> {
                System.out.println("Escolha o modelo");
                exibirModelos();

                oficina.cadastrarAndroid(processarEscolhaModelo(lerInt(6)), lerString());
            }

            case 2 -> {
                oficina.listarAndroides();
            }

            case 3 -> {
                oficina.removerAndroid(escolherAndroidDaOficina());
            }

            case 4 -> {
                oficina.exibirInformacoes(escolherAndroidDaOficina());
            }

            case 5 -> {
                oficina.exibirEstadoAtual(escolherAndroidDaOficina());
            }

            case 6 -> {
                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.TREINAR);
            }

            case 7 -> {

                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.MAPEAR);

            }

            case 8 -> {

                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.DIAGNOSTICAR);

            }

            case 9 -> {
                try {
                    oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.LUBRIFICAR, escolherInsumo());

                } catch (IllegalArgumentException e) {

                }

            }

            case 10 -> {

                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.CARREGAR);

            }

            case 11 -> {

                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.DISPUTAR);

            }

            case 12 -> {

                oficina.processarAtividadeAndroid(escolherAndroidDaOficina(), Atividade.ESPECIAL);

            }

            case 13 -> {

                oficina.reporAlmoxarifado();

            }

            case 14 -> {

                oficina.exibirEstatisticas();

            }

            case 15 -> {

                oficina.exportarEstatisticas();

            }

            case 16 -> {
                oficina.importarAndroides();

            }

            case 17 -> {
                oficina.exportarAndroides();
            }

            case 18 -> {

                System.out.println("Encerrando o sistema...");
                System.exit(0);
            }

            default -> {

                System.out.println("Opção inválida! Tente novamente.");
                this.iniciar();

            }

        }
    }
}
