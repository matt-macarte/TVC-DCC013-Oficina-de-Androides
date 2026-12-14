/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package arquivos;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;


public abstract class LeitorCsv<T> {

    public static final String SEPARADOR = ";";

   
    protected abstract int getNumeroColunas();

    
    protected abstract T converter(String[] campos) throws LinhaInvalidaException;

    
    protected void aoIniciar() {
    }

   
    public final ResultadoLeitura<T> ler(Path arquivo) throws IOException {
        aoIniciar();
        ResultadoLeitura<T> resultado = new ResultadoLeitura<>();

       
        try (BufferedReader leitor = new BufferedReader(
                new InputStreamReader(Files.newInputStream(arquivo), StandardCharsets.UTF_8))) {

            String linha;
            int numeroLinha = 0;
            while ((linha = leitor.readLine()) != null) {
                numeroLinha++;
                if (numeroLinha == 1) {
                    continue; 
                    
                }
                if (linha.trim().isEmpty()) {
                    continue; 
                }
                try {
                    String[] campos = separar(linha);
                    if (campos.length != getNumeroColunas()) {
                        throw new LinhaInvalidaException("quantidade de colunas incorreta (esperado "
                                + getNumeroColunas() + ", encontrado " + campos.length + ")");
                    }
                    resultado.adicionarItem(converter(campos));
                } catch (LinhaInvalidaException e) {
                    resultado.adicionarAviso("Linha " + numeroLinha + " ignorada: " + e.getMessage()
                            + "  -> \"" + linha + "\"");
                }
            }
        }
        return resultado;
    }

    private static String[] separar(String linha) {
        String[] campos = linha.split(SEPARADOR, -1);
        for (int i = 0; i < campos.length; i++) {
            campos[i] = campos[i].trim();
        }
        return campos;
    }

   
    protected static int lerInteiro(String texto, String campo, int minimo, int maximo)
            throws LinhaInvalidaException {
        int valor;
        try {
            valor = Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            throw new LinhaInvalidaException("campo '" + campo + "' não é um número inteiro válido: \""
                    + texto + "\"");
        }
        if (valor < minimo || valor > maximo) {
            throw new LinhaInvalidaException("campo '" + campo + "' fora dos limites (" + minimo + " a "
                    + maximo + "): " + valor);
        }
        return valor;
    }

    
    protected static <E extends Enum<E>> E lerEnum(Class<E> tipo, String texto, String campo)
            throws LinhaInvalidaException {
        try {
            return Enum.valueOf(tipo, texto);
        } catch (IllegalArgumentException e) {
            throw new LinhaInvalidaException(campo + " desconhecido: \"" + texto + "\"");
        }
    }
}
