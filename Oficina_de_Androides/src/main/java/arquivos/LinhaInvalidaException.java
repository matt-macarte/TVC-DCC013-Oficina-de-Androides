package arquivos;


public class LinhaInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public LinhaInvalidaException(String motivo) {
        super(motivo);
    }
}
