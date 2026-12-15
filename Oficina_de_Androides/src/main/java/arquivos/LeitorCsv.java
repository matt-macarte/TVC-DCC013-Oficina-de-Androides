package arquivos;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class LeitorCsv<T> {

    private final String separador;

    public LeitorCsv() {
        this(";");
    }

    public LeitorCsv(String separador) {
        this.separador = separador;
    }

    // Recebe o caminho e a função "mapeadora" (String[] -> T)
    public ResultadoLeitura<T> ler(Path caminho, Function<String[], T> mapeador) throws IOException {
        List<T> itensValidos = new ArrayList<>();
        List<String> erros = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(caminho, StandardCharsets.UTF_8)) {
            String linha = br.readLine(); // Pula a primeira linha (cabeçalho)
            int numeroLinha = 1;

            while ((linha = br.readLine()) != null) {
                numeroLinha++;
                if (linha.isBlank()) continue;

                try {
                    String[] colunas = linha.split(separador, -1);
                    T objeto = mapeador.apply(colunas);
                    itensValidos.add(objeto);
                } catch (Exception e) {
                    erros.add("Linha " + numeroLinha + " inválida: " + e.getMessage());
                }
            }
        }
        return new ResultadoLeitura<>(itensValidos, erros);
    }
}