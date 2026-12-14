/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package arquivos;


public class LinhaInvalidaException extends Exception {

    private static final long serialVersionUID = 1L;

    public LinhaInvalidaException(String motivo) {
        super(motivo);
    }
}
