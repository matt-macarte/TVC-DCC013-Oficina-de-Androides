package arquivos;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Function;

public class GerenciaArquivos {

    private static final DateTimeFormatter FORMATO_DATA_HORA = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");

    public <T> ResultadoLeitura<T> lerCsvSeguro(String caminhoTexto, Function<String[], T> mapeador) {
        if (caminhoTexto == null || caminhoTexto.isBlank()) {
            return ResultadoLeitura.falha("Caminho do arquivo não informado.");
        }
        try {
            Path caminho = Path.of(caminhoTexto.trim());
            LeitorCsv<T> leitor = new LeitorCsv<>();
            return leitor.ler(caminho, mapeador);
        } catch (InvalidPathException e) {
            return ResultadoLeitura.falha("Caminho inválido: " + caminhoTexto);
        } catch (NoSuchFileException e) {
            return ResultadoLeitura.falha("Arquivo não encontrado: " + caminhoTexto);
        } catch (IOException e) {
            return ResultadoLeitura.falha("Erro ao ler '" + caminhoTexto + "': " + e.getMessage());
        }
    }

    public <T> Path exportarComTimestamp(Path pastaSaida, String prefixo, String[] cabecalho,
            List<T> itens, Function<T, String[]> serializador) throws IOException {
        Path destino = gerarCaminhoUnico(pastaSaida, prefixo);
        EscritorCsv<T> escritor = new EscritorCsv<>();
        escritor.escrever(destino, cabecalho, itens, serializador);
        return destino;
    }

    private Path gerarCaminhoUnico(Path pasta, String prefixo) {
        String timestamp = LocalDateTime.now().format(FORMATO_DATA_HORA);
        String nomeBase = prefixo + "_" + timestamp;
        Path candidato = pasta.resolve(nomeBase + ".csv");

        int sufixo = 2;
        while (Files.exists(candidato)) {
            candidato = pasta.resolve(nomeBase + "_" + sufixo + ".csv");
            sufixo++;
        }
        return candidato;
    }
}
