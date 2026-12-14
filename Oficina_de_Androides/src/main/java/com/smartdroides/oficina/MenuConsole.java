/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.oficina;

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

    public void iniciar() {

        int opcao = -1;

        System.out.println("\nDigite uma opção: ");
        opcao = leitor.nextInt();

        while (!leitor.hasNextInt() || opcao < 1 || opcao > 18) {
            System.out.print("Digite um número válido: ");
            leitor.next();
            opcao = leitor.nextInt();
        }
        
//        leitor.close();
        
        processarEscolha(opcao);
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

    private void processarEscolha(int escolha) {
        
        switch (escolha) {
            
            case 1:
                oficina.cadastrarAndroid();
                break;

            case 2:
                oficina.listarAndroides();
                break;

            case 3:
                oficina.removerAndroid();
                break;

            case 4:
                oficina.exibirInformacoes();
                break;

            case 5:
                oficina.exibirEstadoAtual();
                break;

            case 6:
                oficina.treinarNoCircuito();
                break;

            case 7:
                oficina.mapearSetor();
                break;

            case 8:
                oficina.executarDiagnostico();
                break;

            case 9:
                oficina.lubrificar();
                break;

            case 10:
                oficina.recarregar();
                break;

            case 11:
                oficina.disputarCompeticao();
                break;

            case 12:
                oficina.usarHabilidadeEspecial();
                break;

            case 13:
                oficina.reporAlmoxarifado();
                break;

            case 14:
                oficina.exibirEstatisticas();
                break;

            case 15:
                oficina.exportarEstatisticas();
                break;

            case 16:
                oficina.importarAndroides();
                break;

            case 17:
                oficina.exportarAndroides();
                break;

            case 18:
                System.out.println("Encerrando o sistema...");
                break;

            default:
                System.out.println("Opção inválida! Tente novamente.");
                this.iniciar();
                break;
                
        }
    }
}
