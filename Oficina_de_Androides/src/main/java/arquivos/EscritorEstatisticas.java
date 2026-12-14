/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author janin
 */
package arquivos;

import java.util.Map;

public class EscritorEstatisticas extends EscritorCsv<Map.Entry<String, String>> {

    @Override
    protected String getPrefixo() {
        return "estatisticas";
    }

    @Override
    protected String getCabecalho() {
        return "indicador;valor";
    }

    @Override
    protected String[] paraCampos(Map.Entry<String, String> item) {
        return new String[] { item.getKey(), item.getValue() };
    }
}
