package arquivos;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.function.Function;

public class EscritorCsv<T> {

    private final String separador;

    public EscritorCsv() {
        this(";");
    }

    public EscritorCsv(String separador) {
        this.separador = separador;
    }

    public void escrever(Path caminho, String[] cabecalho, List<T> itens, Function<T, String[]> serializador) throws IOException {
        if (caminho.getParent() != null) {
            Files.createDirectories(caminho.getParent());
        }

        try (BufferedWriter bw = Files.newBufferedWriter(caminho, StandardCharsets.UTF_8)) {
            bw.write(String.join(separador, cabecalho));
            bw.newLine();

            for (T item : itens) {
                String[] colunas = serializador.apply(item);
                bw.write(String.join(separador, colunas));
                bw.newLine();
            }
        }
    }
}