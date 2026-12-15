package com.smartdroides.oficina;

import com.smartdroides.almoxarifado.Insumo;
import com.smartdroides.androides.Android;
import com.smartdroides.androides.Android.Atividade;
import com.smartdroides.habilidades.AutoReparavel;
import com.smartdroides.habilidades.Autodidata;
import com.smartdroides.habilidades.Holografico;
import com.smartdroides.habilidades.Submersivel;
import com.smartdroides.habilidades.Voador;
import com.smartdroides.oficina.Oficina.ModeloAndroid;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MenuConsole {

    private final Oficina oficina;
    private final Scanner leitor;

    public MenuConsole(Oficina oficina) {
        this.oficina = oficina;
        this.leitor = new Scanner(System.in);
    }

    // ==================== LEITURA DE ENTRADAS ====================
    private int lerInt(int min, int max) {
        while (true) {
            try {
                String entrada = leitor.nextLine().trim();
                int valor = Integer.parseInt(entrada);
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.print("Opção fora do intervalo (" + min + " a " + max + "). Tente novamente: ");
            } catch (NumberFormatException e) {
                System.out.print("Entrada inválida! Digite apenas números: ");
            }
        }
    }

    private String lerStringNaoVazia(String prompt) {
        while (true) {
            System.out.print(prompt);
            String texto = leitor.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("ERRO: O texto não pode ficar em branco.");
        }
    }

    // ==================== MENU PRINCIPAL ====================
    public void iniciar() {
        boolean executando = true;

        while (executando) {
            exibirMenuPrincipal();
            int escolha = lerInt(0, 4);

            try {
                switch (escolha) {
                    case 1 ->
                        menuGerenciarAndroides();
                    case 2 ->
                        menuConsultasEEstatisticas();
                    case 3 ->
                        menuExecutarAtividade();
                    case 4 ->
                        menuAlmoxarifadoEArquivos();
                    case 0 -> {
                        System.out.println("Encerrando o sistema...");
                        leitor.close();
                        executando = false;
                    }
                }
            } catch (RuntimeException e) {
                System.out.println("\n[AVISO] " + e.getMessage());
            }
        }
    }

    private void exibirMenuPrincipal() {
        System.out.println("\n================ OFICINA DE ANDROIDES ================");
        System.out.println("1 - Gerenciar Androides (Cadastrar / Remover)");
        System.out.println("2 - Consultas e Estatísticas");
        System.out.println("3 - Executar Atividade com Androide");
        System.out.println("4 - Almoxarifado e Arquivos (CSV)");
        System.out.println("0 - Encerrar Sistema");
        System.out.print("Escolha uma categoria: ");
    }

    // ==================== SUBMENU 1: GERENCIAR ANDROIDES ====================
    private void menuGerenciarAndroides() {
        System.out.println("\n--- GERENCIAR ANDROIDES ---");
        System.out.println("1 - Cadastrar Novo Androide");
        System.out.println("2 - Remover Androide");
        System.out.println("0 - Voltar");
        System.out.print("Opção: ");

        int opcao = lerInt(0, 2);
        switch (opcao) {
            case 1 -> {
                ModeloAndroid modelo = escolherModelo();
                String nome = lerStringNaoVazia("Digite o nome do androide: ");
                oficina.cadastrarAndroid(modelo, nome);
                System.out.println("Androide cadastrado com sucesso!");
            }
            case 2 -> {
                int index = escolherAndroidDaOficina();
                oficina.removerAndroid(index);
                System.out.println("Androide removido com sucesso!");
            }
            case 0 -> {
                /* Apenas retorna ao menu principal */ }
        }
    }

    // ==================== SUBMENU 2: CONSULTAS E ESTATÍSTICAS ====================
    private void menuConsultasEEstatisticas() {
        System.out.println("\n--- CONSULTAS E ESTATÍSTICAS ---");
        System.out.println("1 - Listar Todos os Androides");
        System.out.println("2 - Exibir Informações Detalhadas de um Androide");
        System.out.println("3 - Exibir Estado Atual de um Androide");
        System.out.println("4 - Exibir Estatísticas Gerais da Oficina");
        System.out.println("0 - Voltar");
        System.out.print("Opção: ");

        int opcao = lerInt(0, 4);
        switch (opcao) {
            case 1 ->
                oficina.listarAndroides();
            case 2 ->
                oficina.exibirInformacoes(escolherAndroidDaOficina());
            case 3 ->
                oficina.exibirEstadoAtual(escolherAndroidDaOficina());
            case 4 -> {
                oficina.atualizarEstatisticas();
                oficina.exibirEstatisticas();
            }
            case 0 -> {
                /* Volta */ }
        }
    }

    // ==================== SUBMENU 3: ATIVIDADES DO ANDROIDE ====================
    private void menuExecutarAtividade() {
        // Primeiro escolhe o androide, depois vê o que ele pode fazer!
        int index = escolherAndroidDaOficina();
        Android selecionado = oficina.getAndroid(index);

        System.out.println("\n--- ATIVIDADES PARA: " + selecionado.getNome() + " ---");
        System.out.println("1 - Treinar no Circuito");
        System.out.println("2 - Mapear Setor");
        System.out.println("3 - Executar Diagnóstico");
        System.out.println("4 - Lubrificar");
        System.out.println("5 - Recarregar");
        System.out.println("6 - Disputar Competição de Robótica");
        System.out.println("7 - Usar Habilidade Especial");
        System.out.println("0 - Voltar");
        System.out.print("Escolha a atividade: ");

        int opcao = lerInt(0, 7);
        switch (opcao) {
            case 1 ->
                oficina.processarAtividadeAndroid(index, Atividade.TREINAR);
            case 2 ->
                oficina.processarAtividadeAndroid(index, Atividade.MAPEAR);
            case 3 ->
                oficina.processarAtividadeAndroid(index, Atividade.DIAGNOSTICAR);
            case 4 -> {
                Insumo insumo = escolherInsumo();
                oficina.processarAtividadeAndroid(index, Atividade.LUBRIFICAR, insumo);
            }
            case 5 ->
                oficina.processarAtividadeAndroid(index, Atividade.CARREGAR);
            case 6 ->
                oficina.processarAtividadeAndroid(index, Atividade.DISPUTAR);
            case 7 -> {
                Atividade habilidade = escolherHabilidadeEspecial(selecionado);
                oficina.processarAtividadeAndroid(index, habilidade);
            }
            case 0 -> {
                /* Volta */ }
        }
    }

    // ==================== SUBMENU 4: ALMOXARIFADO E ARQUIVOS ====================
    private void menuAlmoxarifadoEArquivos() {
        System.out.println("\n--- ALMOXARIFADO E DADOS (CSV) ---");
        System.out.println("1 - Exibir Estoque do Almoxarifado");
        System.out.println("2 - Repor Almoxarifado");
        System.out.println("3 - Exportar Estatísticas (CSV)");
        System.out.println("4 - Importar Androides (CSV)");
        System.out.println("5 - Exportar Androides (CSV)");
        System.out.println("0 - Voltar");
        System.out.print("Opção: ");

        int opcao = lerInt(0, 5);
        switch (opcao) {
            case 1 ->
                oficina.exibirEstoqueAlmoxarifado();
            case 2 -> {
                oficina.reporAlmoxarifado();
                System.out.println("Almoxarifado reposto!");
            }
            case 3 ->
                oficina.exportarEstatisticas();
            case 4 -> {
                String caminho = lerStringNaoVazia("Digite o caminho do arquivo CSV (ex: saida/androides_20261214_220000.csv): ");
                oficina.importarAndroides(caminho);
            }
            case 5 ->
                oficina.exportarAndroides();
            case 0 -> {
                /* Volta */ }
        }
    }

    // ==================== AUXILIARES DE SELEÇÃO ====================
    private ModeloAndroid escolherModelo() {
        System.out.println("\nMODELOS DE ANDROIDE DISPONÍVEIS:");
        ModeloAndroid[] modelos = ModeloAndroid.values();
        for (int i = 0; i < modelos.length; i++) {
            System.out.println((i + 1) + " - " + modelos[i]);
        }
        System.out.print("Escolha o modelo: ");
        int opcao = lerInt(1, modelos.length);
        return modelos[opcao - 1];
    }

    private int escolherAndroidDaOficina() {
        int qt = oficina.listarAndroides();
        if (qt == 0) {
            throw new IllegalStateException("Não há androides cadastrados na oficina.");
        }
        System.out.print("Escolha o número do androide (ou 0 para cancelar): ");
        int escolha = lerInt(0, qt);
        if (escolha == 0) {
            throw new IllegalStateException("Operação cancelada pelo usuário.");
        }
        return escolha;
    }

    private Insumo escolherInsumo() {
        System.out.println("\nESCOLHA UM INSUMO (sujeito a disponibilidade no estoque):");
        Insumo[] insumos = Insumo.values();
        for (int i = 0; i < insumos.length; i++) {
            System.out.println((i + 1) + " - " + insumos[i]);
        }
        System.out.print("Escolha o insumo: ");
        int opcao = lerInt(1, insumos.length);
        return insumos[opcao - 1];
    }

    private Atividade escolherHabilidadeEspecial(Android android) {
        List<Atividade> disponiveis = new ArrayList<>();
        List<String> descricoes = new ArrayList<>();

        if (android instanceof Voador) {
            disponiveis.add(Atividade.VOAR);
            descricoes.add("Voar (Voador)");
        }
        if (android instanceof Holografico) {
            disponiveis.add(Atividade.PROJETAR_HOLOGRAMA);
            descricoes.add("Projetar Holograma (Holográfico)");
        }
        if (android instanceof Submersivel) {
            disponiveis.add(Atividade.SUBMERGIR);
            descricoes.add("Submergir (Submersível)");
        }
        if (android instanceof AutoReparavel) {
            disponiveis.add(Atividade.AUTO_REPARAR);
            descricoes.add("Executar Auto-Reparo (AutoReparável)");
        }
        if (android instanceof Autodidata) {
            disponiveis.add(Atividade.APRENDER_REFORCO);
            descricoes.add("Aprender por Reforço (Autodidata)");
        }

        if (disponiveis.isEmpty()) {
            throw new IllegalStateException("O modelo " + android.getClass().getSimpleName() + " não possui habilidades especiais.");
        }

        if (disponiveis.size() == 1) {
            return disponiveis.get(0);
        }

        System.out.println("\nEste androide possui múltiplas habilidades. Qual deseja usar?");
        for (int i = 0; i < descricoes.size(); i++) {
            System.out.println((i + 1) + " - " + descricoes.get(i));
        }
        System.out.print("Escolha a habilidade: ");
        int escolha = lerInt(1, disponiveis.size());
        return disponiveis.get(escolha - 1);
    }
}
