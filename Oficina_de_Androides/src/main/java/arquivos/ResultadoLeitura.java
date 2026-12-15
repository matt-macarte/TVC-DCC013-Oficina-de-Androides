package arquivos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ResultadoLeitura<T> {

    private final List<T> itens;
    private final List<String> avisos;

    public ResultadoLeitura(List<T> itens, List<String> avisos) {
        this.itens = new ArrayList<>(itens);
        this.avisos = new ArrayList<>(avisos);
    }

    public static <T> ResultadoLeitura<T> falha(String aviso) {
        return new ResultadoLeitura<>(Collections.emptyList(), List.of(aviso));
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
