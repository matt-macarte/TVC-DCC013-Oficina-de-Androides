package com.smartdroides.oficina;

import arquivos.GerenciaArquivos;
import arquivos.ResultadoLeitura;
import com.smartdroides.almoxarifado.Almoxarifado;
import com.smartdroides.almoxarifado.Insumo;
import com.smartdroides.androides.*;
import com.smartdroides.androides.Android.Atividade;
import com.smartdroides.habilidades.*;
import java.io.IOException;
import java.nio.file.Path;
import java.util.*;
import java.util.List;

public class Oficina {

    public enum ModeloAndroid {
        FALCAO,
        FALCAO_ORBITAL,
        HOLO,
        NAUTILUS,
        SENTINELA,
        TITA
    }

    // ==================== CONSTANTES DE ARQUIVOS ====================
    private static final String CAMINHO_ANDROIDES_INICIAL = "dados/androides.csv";
    private static final String CAMINHO_ESTOQUE_INICIAL = "dados/estoque.csv";
    private static final Path PASTA_SAIDA = Path.of("saida");

    private static final String[] CABECALHO_ANDROIDES = {
        "modelo", "nome", "idade", "nivel", "experiencia", "bateria", "lubrificacao", "estabilidade"
    };
    private static final String[] CABECALHO_ESTATISTICAS = {
        "indicador", "valor"
    };

    // ==================== ATRIBUTOS ====================
    private final List<Android> listaAndroides = new ArrayList<>();
    private final Almoxarifado almoxarifado = new Almoxarifado();
    private final GerenciaArquivos gerenciaArquivos = new GerenciaArquivos();

    private int totalAndroidesCriados = 0;
    private int unidadesTempo = 0;

    private final Map<ModeloAndroid, Integer> qtdPorModelo = new EnumMap<>(ModeloAndroid.class);
    private int qtAndroidesAtivos = 0;
    private int qtAndroidesDesativados = 0;
    private Android androidMaiorNivel;
    private Android androidMenorNivel;

    public Oficina() {
        carregarDadosIniciais();
        atualizarEstatisticas();
    }

    // ==================== GESTÃO DA FROTA ====================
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
            throw new IllegalArgumentException("Já existe um androide cadastrado com essas características.");
        }

        listaAndroides.add(novo);
        totalAndroidesCriados++;
    }

    public void removerAndroid(int indexMenu) {
        Android alvo = getAndroid(indexMenu);
        listaAndroides.remove(alvo);
    }

    public Android getAndroid(int indexMenu) {
        int pos = indexMenu - 1;
        if (pos < 0 || pos >= listaAndroides.size()) {
            throw new IndexOutOfBoundsException("Índice de androide inválido.");
        }
        return listaAndroides.get(pos);
    }

    public int listarAndroides() {
        if (listaAndroides.isEmpty()) {
            System.out.println("Frota vazia. Não há androides cadastrados.");
            return 0;
        }

        for (int i = 0; i < listaAndroides.size(); i++) {
            System.out.println((i + 1) + ". " + listaAndroides.get(i).getNome()
                    + " (" + listaAndroides.get(i).getClass().getSimpleName() + ")");
        }
        return listaAndroides.size();
    }

    // ==================== EXECUÇÃO DE ATIVIDADES ====================
    public void processarAtividadeAndroid(int indexMenu, Atividade atividade) {
        processarAtividadeAndroid(indexMenu, atividade, null);
    }

    public void processarAtividadeAndroid(int indexMenu, Atividade atividade, Insumo insumo) {
        Android android = getAndroid(indexMenu);

        switch (atividade) {
            case TREINAR ->
                android.treinarNoCircuito();
            case MAPEAR ->
                android.mapearSetor();
            case DIAGNOSTICAR ->
                android.executarDiagnostico();
            case DISPUTAR ->
                android.disputarCompeticao();
            case CARREGAR ->
                android.carregar();
            case LUBRIFICAR -> {
                if (insumo == null) {
                    throw new IllegalArgumentException("É necessário informar um insumo para lubrificar.");
                }
                if (almoxarifado.getQuantidade(insumo) <= 0) {
                    throw new IllegalStateException("Insumo indisponível no almoxarifado: " + insumo);
                }
                android.lubrificar(insumo);
                almoxarifado.retirar(insumo);
            }
            case VOAR -> {
                if (android instanceof Voador v) {
                    v.voar();
                } else {
                    throw new IllegalArgumentException("Este androide não possui a habilidade Voador.");
                }
            }
            case PROJETAR_HOLOGRAMA -> {
                if (android instanceof Holografico h) {
                    h.projetarHolograma();
                } else {
                    throw new IllegalArgumentException("Este androide não possui a habilidade Holográfico.");
                }
            }
            case SUBMERGIR -> {
                if (android instanceof Submersivel s) {
                    s.submergir();
                } else {
                    throw new IllegalArgumentException("Este androide não possui a habilidade Submersível.");
                }
            }
            case AUTO_REPARAR -> {
                if (android instanceof AutoReparavel a) {
                    a.executarAutoReparo();
                } else {
                    throw new IllegalArgumentException("Este androide não possui a habilidade AutoReparável.");
                }
            }
            case APRENDER_REFORCO -> {
                if (android instanceof Autodidata auto) {
                    auto.aprenderPorReforco();
                } else {
                    throw new IllegalArgumentException("Este androide não possui a habilidade Autodidata.");
                }
            }
        }

        passarTempo();
    }

    private void passarTempo() {
        unidadesTempo++;
        if (unidadesTempo % 5 == 0) {
            for (Android a : listaAndroides) {
                if (a.estaAtivo()) {
                    a.desgasteDoTempo();
                }
            }
        }
    }

    // ==================== CONSULTAS E ESTATÍSTICAS ====================
    public void exibirInformacoes(int indexMenu) {
        getAndroid(indexMenu).exibirInformacoes();
    }

    public void exibirEstadoAtual(int indexMenu) {
        getAndroid(indexMenu).exibirEstadoAtual();
    }

    public void atualizarEstatisticas() {
        quantificarModelos();
        quantificarAndroidesAtivos();
        calcularMinMaxNiveis();
    }

    private void quantificarModelos() {
        for (ModeloAndroid m : ModeloAndroid.values()) {
            qtdPorModelo.put(m, 0);
        }
        for (Android a : listaAndroides) {
            ModeloAndroid modelo = identificarModelo(a);
            qtdPorModelo.put(modelo, qtdPorModelo.get(modelo) + 1);
        }
    }

    private ModeloAndroid identificarModelo(Android a) {
        if (a instanceof FalcaoOrbital) {
            return ModeloAndroid.FALCAO_ORBITAL;
        }
        if (a instanceof Falcao) {
            return ModeloAndroid.FALCAO;
        }
        if (a instanceof Holo) {
            return ModeloAndroid.HOLO;
        }
        if (a instanceof Nautilus) {
            return ModeloAndroid.NAUTILUS;
        }
        if (a instanceof Sentinela) {
            return ModeloAndroid.SENTINELA;
        }
        if (a instanceof Tita) {
            return ModeloAndroid.TITA;
        }
        throw new IllegalStateException("Modelo de androide desconhecido.");
    }

    private void quantificarAndroidesAtivos() {
        qtAndroidesAtivos = 0;
        qtAndroidesDesativados = 0;
        for (Android a : listaAndroides) {
            if (a.estaAtivo()) {
                qtAndroidesAtivos++;
            } else {
                qtAndroidesDesativados++;
            }
        }
    }

    private void calcularMinMaxNiveis() {
        if (listaAndroides.isEmpty()) {
            androidMaiorNivel = null;
            androidMenorNivel = null;
            return;
        }
        androidMaiorNivel = listaAndroides.get(0);
        androidMenorNivel = listaAndroides.get(0);
        for (Android a : listaAndroides) {
            if (a.getNivel() > androidMaiorNivel.getNivel()) {
                androidMaiorNivel = a;
            }
            if (a.getNivel() < androidMenorNivel.getNivel()) {
                androidMenorNivel = a;
            }
        }
    }

    public void exibirEstatisticas() {
        atualizarEstatisticas();
        int turnoAtual = (unidadesTempo / 5) + 1;

        System.out.println("\n===== ESTATÍSTICAS DA OFICINA =====");
        System.out.println("Turno atual: " + turnoAtual + " (Unidades de tempo: " + unidadesTempo + ")");
        System.out.println("Total de androides já criados: " + totalAndroidesCriados);
        System.out.println("Ativos: " + qtAndroidesAtivos + " | Desativados: " + qtAndroidesDesativados);

        System.out.println("\nQuantidade por modelo:");
        for (ModeloAndroid modelo : ModeloAndroid.values()) {
            System.out.println(" - " + modelo + ": " + qtdPorModelo.get(modelo));
        }

        System.out.println();
        if (androidMaiorNivel != null && androidMenorNivel != null) {
            System.out.println("Maior nível: " + androidMaiorNivel.getNome() + " (Nível " + androidMaiorNivel.getNivel() + ")");
            System.out.println("Menor nível: " + androidMenorNivel.getNome() + " (Nível " + androidMenorNivel.getNivel() + ")");
        } else {
            System.out.println("Maior/Menor nível: Nenhum androide cadastrado.");
        }

        System.out.println();
        almoxarifado.exibirEstoque();
    }

    // ==================== ALMOXARIFADO E PERSISTÊNCIA ====================
    public void reporAlmoxarifado() {
        almoxarifado.repor();
    }

    public void exibirEstoqueAlmoxarifado() {
        almoxarifado.exibirEstoque();
    }

    private void carregarDadosIniciais() {
        importarAndroides(CAMINHO_ANDROIDES_INICIAL);
        carregarEstoqueInicial();
    }

    private void carregarEstoqueInicial() {
        Set<Insumo> insumosLidos = EnumSet.noneOf(Insumo.class);

        ResultadoLeitura< Map.Entry<  Insumo, Integer>> resultado = gerenciaArquivos.lerCsvSeguro(
                CAMINHO_ESTOQUE_INICIAL,
                campos -> {
                    if (campos.length != 2) {
                        throw new IllegalArgumentException("esperadas 2 colunas, encontradas " + campos.length);
                    }
                    Insumo insumo = parseEnum(Insumo.class, campos[0], "insumo");
                    int quantidade = parseInteiro(campos[1], "quantidade", 0, Integer.MAX_VALUE);

                    if (!insumosLidos.add(insumo)) {
                        throw new IllegalArgumentException("insumo repetido: " + insumo);
                    }
                    return Map.entry(insumo, quantidade);
                }
        );

        exibirAvisosLeitura(CAMINHO_ESTOQUE_INICIAL, resultado.getAvisos());

        for (Map.Entry<Insumo, Integer> item : resultado.getItens()) {
            almoxarifado.definirQuantidade(item.getKey(), item.getValue());
        }
    }

    public void importarAndroides(String caminhoArquivo) {
        ResultadoLeitura<Android> resultado = gerenciaArquivos.lerCsvSeguro(
                caminhoArquivo,
                this::converterLinhaParaAndroid
        );

        exibirAvisosLeitura(caminhoArquivo, resultado.getAvisos());

        int importados = 0;
        for (Android candidato : resultado.getItens()) {
            if (listaAndroides.contains(candidato)) {
                System.out.println("Aviso (" + caminhoArquivo + "): androide duplicado ignorado -> " + candidato.getNome());
            } else {
                listaAndroides.add(candidato);
                totalAndroidesCriados++;
                importados++;
            }
        }
        System.out.println(importados + " androide(s) importado(s) de '" + caminhoArquivo + "'.");
    }

    public void exportarAndroides() {
        try {
            Path arquivoGerado = gerenciaArquivos.exportarComTimestamp(
                    PASTA_SAIDA,
                    "androides",
                    CABECALHO_ANDROIDES,
                    listaAndroides,
                    a -> new String[]{
                        identificarModelo(a).name(),
                        a.getNome(),
                        String.valueOf(a.getIdade()),
                        String.valueOf(a.getNivel()),
                        String.valueOf(a.getExperiencia()),
                        String.valueOf(a.getBateria()),
                        String.valueOf(a.getLubrificacao()),
                        String.valueOf(a.getEstabilidade())
                    }
            );
            System.out.println("Androides exportados com sucesso para: " + arquivoGerado);
        } catch (IOException e) {
            System.out.println("Erro ao exportar androides: " + e.getMessage());
        }
    }

    public void exportarEstatisticas() {
        atualizarEstatisticas();
        int turnoAtual = (unidadesTempo / 5) + 1;

        List<Map.Entry <String, String>> linhas = new ArrayList<>();
        linhas.add(Map.entry("turno_atual", String.valueOf(turnoAtual)));
        linhas.add(Map.entry("unidades_tempo", String.valueOf(unidadesTempo)));
        linhas.add(Map.entry("total_androides_criados", String.valueOf(totalAndroidesCriados)));
        linhas.add(Map.entry("androides_ativos", String.valueOf(qtAndroidesAtivos)));
        linhas.add(Map.entry("androides_desativados", String.valueOf(qtAndroidesDesativados)));

        for (ModeloAndroid m : ModeloAndroid.values()) {
            linhas.add(Map.entry("qtd_" + m.name().toLowerCase(), String.valueOf(qtdPorModelo.get(m))));
        }

        linhas.add(Map.entry("maior_nivel", androidMaiorNivel != null ? androidMaiorNivel.getNome() + " (" + androidMaiorNivel.getNivel() + ")" : "N/A"));
        linhas.add(Map.entry("menor_nivel", androidMenorNivel != null ? androidMenorNivel.getNome() + " (" + androidMenorNivel.getNivel() + ")" : "N/A"));

        try {
            Path arquivoGerado = gerenciaArquivos.exportarComTimestamp(
                    PASTA_SAIDA,
                    "estatisticas",
                    CABECALHO_ESTATISTICAS,
                    linhas,
                    entry -> new String[]{entry.getKey(), entry.getValue()}
            );
            System.out.println("Estatísticas exportadas com sucesso para: " + arquivoGerado);
        } catch (IOException e) {
            System.out.println("Erro ao exportar estatísticas: " + e.getMessage());
        }
    }

    // ==================== HELPERS DE PARSE DO CSV ====================
    private Android converterLinhaParaAndroid(String[] campos) {
        if (campos.length != 8) {
            throw new IllegalArgumentException("esperadas 8 colunas, encontradas " + campos.length);
        }

        ModeloAndroid modelo = parseEnum(ModeloAndroid.class, campos[0], "modelo");
        String nome = campos[1].trim();
        if (nome.isEmpty()) {
            throw new IllegalArgumentException("nome vazio");
        }

        int idade = parseInteiro(campos[2], "idade", 0, Integer.MAX_VALUE);
        int nivel = parseInteiro(campos[3], "nivel", 0, 99);
        int experiencia = parseInteiro(campos[4], "experiencia", 0, 99);
        int bateria = parseInteiro(campos[5], "bateria", 0, 99);
        int lubrificacao = parseInteiro(campos[6], "lubrificacao", 0, 99);
        int estabilidade = parseInteiro(campos[7], "estabilidade", 0, 99);

        return switch (modelo) {
            case FALCAO ->
                new Falcao(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case FALCAO_ORBITAL ->
                new FalcaoOrbital(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case HOLO ->
                new Holo(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case NAUTILUS ->
                new Nautilus(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case SENTINELA ->
                new Sentinela(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
            case TITA ->
                new Tita(nome, idade, nivel, experiencia, bateria, lubrificacao, estabilidade);
        };
    }

    private <E extends Enum<E>> E parseEnum(Class<E> tipoEnum, String valor, String nomeCampo) {
        try {
            return Enum.valueOf(tipoEnum, valor.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(nomeCampo + " inválido '" + valor + "'");
        }
    }

    private int parseInteiro(String valor, String nomeCampo, int min, int max) {
        try {
            int numero = Integer.parseInt(valor.trim());
            if (numero < min || numero > max) {
                throw new IllegalArgumentException(nomeCampo + " fora dos limites (" + min + ".." + max + "): " + numero);
            }
            return numero;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(nomeCampo + " não é um número inteiro válido: '" + valor + "'");
        }
    }

    private void exibirAvisosLeitura(String origem, List<String> avisos) {
        for (String aviso : avisos) {
            System.out.println("Aviso [" + origem + "]: " + aviso);
        }
    }
}
