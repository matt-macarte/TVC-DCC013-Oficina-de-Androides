/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package arquivos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public class ResultadoLeitura<T> {

    private final List<T> itens = new ArrayList<>();
    private final List<String> avisos = new ArrayList<>();

    public static <T> ResultadoLeitura<T> falha(String aviso) {
        ResultadoLeitura<T> resultado = new ResultadoLeitura<>();
        resultado.adicionarAviso(aviso);
        return resultado;
    }

    void adicionarItem(T item) {
        itens.add(item);
    }

    void adicionarAviso(String aviso) {
        avisos.add(aviso);
    }

    public List<T> getItens() {
        return Collections.unmodifiableList(itens);
    }

    public List<String> getAvisos() {
        return Collections.unmodifiableList(avisos);
    }

    public boolean temAvisos() {
        return !avisos.isEmpty();
    }
}