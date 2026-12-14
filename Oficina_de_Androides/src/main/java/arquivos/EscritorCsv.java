/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author janin
 */
package arquivos;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Collection;


public abstract class EscritorCsv<T> {

    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
    private static final int MAXIMO_TENTATIVAS = 1000;

   
    protected abstract String getPrefixo();

    
    protected abstract String getCabecalho();

    
    protected abstract String[] paraCampos(T item);

    
    public final Path escrever(Path pasta, Collection<? extends T> itens) throws IOException {
        Files.createDirectories(pasta);
        String base = getPrefixo() + "_" + LocalDateTime.now().format(FORMATO_DATA);

        for (int tentativa = 1; tentativa <= MAXIMO_TENTATIVAS; tentativa++) {
            String sufixo = (tentativa == 1) ? "" : "_" + tentativa;
            Path destino = pasta.resolve(base + sufixo + ".csv");
            try (BufferedWriter escritor = Files.newBufferedWriter(destino, StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE_NEW, StandardOpenOption.WRITE)) {
                gravar(escritor, itens);
                return destino;
            } catch (FileAlreadyExistsException e) {
               
            }
        }
        throw new IOException("Não foi possível gerar um nome livre para o arquivo em " + pasta);
    }

    private void gravar(BufferedWriter escritor, Collection<? extends T> itens) throws IOException {
        escritor.write(getCabecalho());
        escritor.newLine();
        for (T item : itens) {
            escritor.write(montarLinha(paraCampos(item)));
            escritor.newLine();
        }
    }

    private static String montarLinha(String[] campos) {
        StringBuilder linha = new StringBuilder();
        for (int i = 0; i < campos.length; i++) {
            if (i > 0) {
                linha.append(LeitorCsv.SEPARADOR);
            }
            linha.append(sanitizar(campos[i]));
        }
        return linha.toString();
    }

    
    protected static String sanitizar(String valor) {
        return valor == null ? "" : valor.replace(';', ' ').replace('\r', ' ').replace('\n', ' ');
    }
}
