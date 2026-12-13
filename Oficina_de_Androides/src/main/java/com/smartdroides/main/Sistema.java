package com.smartdroides.main;

import java.util.Scanner;

/**
 *
 * @author janin
 */
public class Sistema {

    public static void main(String[] args) {

        Scanner leitor = new Scanner(System.in);
        Oficina oficina = new Oficina();

        int opcao;

        do {

            System.out.println("\n===== OFICINA DE ANDROIDES =====");
            System.out.println("1 - Cadastrar Androide");
            System.out.println("2 - Listar Androides Cadastrados");
            System.out.println("3 - Remover Androide");
            System.out.println("4 - Exibir Informações do Androide");
            System.out.println("5 - Exibir Estado Atual do Androide");
            System.out.println("6 - Treinar no Circuito");
            System.out.println("7 - Mapear Setor");
            System.out.println("8 - Executar Diagnóstico");
            System.out.println("9 - Lubrificar");
            System.out.println("10 - Recarregar");
            System.out.println("11 - Disputar Competição de Robótica");
            System.out.println("12 - Usar Habilidade Especial");
            System.out.println("13 - Repor Almoxarifado");
            System.out.println("14 - Exibir Estatísticas");
            System.out.println("15 - Exportar Estatísticas (CSV)");
            System.out.println("16 - Importar Androides (CSV)");
            System.out.println("17 - Exportar Androides (CSV)");
            System.out.println("18 - Encerrar Sistema");

            System.out.print("\nDigite uma opção: ");

            while (!leitor.hasNextInt()) {
                leitor.nextLine(); // descarta a linha inválida
                System.out.print("Entrada inválida! Digite um número: ");
            }
            opcao = leitor.nextInt();
            leitor.nextLine(); // consome o Enter que sobrou

            try {
                switch (opcao) {

                    case 1:
                        oficina.cadastrarAndroide();
                        break;

                    case 2:
                        oficina.listarAndroides();
                        break;

                    case 3:
                        oficina.removerAndroide();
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
                        break;
                }
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
                System.out.println("Tente novamente.");
            }

        } while (opcao != 18);

        leitor.close();
    }
}