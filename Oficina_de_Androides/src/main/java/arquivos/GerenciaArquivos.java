///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//
///**
// *
// * @author janin
// */
//package arquivos;
//
//import androide.Androide;
//import almoxarifado.Insumo;
//
//import java.io.IOException;
//import java.nio.file.InvalidPathException;
//import java.nio.file.NoSuchFileException;
//import java.nio.file.Path;
//import java.nio.file.Paths;
//import java.util.Collection;
//import java.util.Map;
//
//
//public class GerenciaArquivos {
//
//    public static final Path ARQUIVO_ANDROIDES = Paths.get("dados", "androides.csv");
//    public static final Path ARQUIVO_ESTOQUE = Paths.get("dados", "estoque.csv");
//    public static final Path PASTA_SAIDA = Paths.get("saida");
//
//    private final LeitorAndroides leitorAndroides;
//    private final LeitorEstoque leitorEstoque = new LeitorEstoque();
//    private final EscritorAndroides escritorAndroides = new EscritorAndroides();
//    private final EscritorEstatisticas escritorEstatisticas = new EscritorEstatisticas();
//
//    public GerenciaArquivos(FabricaAndroide fabrica) {
//        this.leitorAndroides = new LeitorAndroides(fabrica);
//    }
//
//     
//    public ResultadoLeitura<Androide> carregarAndroidesIniciais() {
//        return lerSeguro(leitorAndroides, ARQUIVO_ANDROIDES);
//    }
//
//    
//    public ResultadoLeitura<Map.Entry<Insumo, Integer>> carregarEstoque() {
//        return lerSeguro(leitorEstoque, ARQUIVO_ESTOQUE);
//    }
//
//    
//    public ResultadoLeitura<Androide> importarAndroides(String caminho) {
//        if (caminho == null || caminho.trim().isEmpty()) {
//            return ResultadoLeitura.falha("Caminho do arquivo não informado.");
//        }
//        try {
//            return lerSeguro(leitorAndroides, Paths.get(caminho.trim()));
//        } catch (InvalidPathException e) {
//            return ResultadoLeitura.falha("Caminho inválido: " + caminho.trim());
//        }
//    }
//
//    
//    public Path exportarAndroides(Collection<? extends Androide> androides) throws IOException {
//        return escritorAndroides.escrever(PASTA_SAIDA, androides);
//    }
//
//     
//    public Path exportarEstatisticas(Map<String, String> estatisticas) throws IOException {
//        return escritorEstatisticas.escrever(PASTA_SAIDA, estatisticas.entrySet());
//    }
//
//    private static <T> ResultadoLeitura<T> lerSeguro(LeitorCsv<T> leitor, Path arquivo) {
//        try {
//            return leitor.ler(arquivo);
//        } catch (NoSuchFileException e) {
//            return ResultadoLeitura.falha("Arquivo não encontrado: " + arquivo);
//        } catch (IOException | RuntimeException e) {
//            return ResultadoLeitura.falha("Não foi possível ler '" + arquivo + "': " + e.getMessage());
//        }
//    }
//}
