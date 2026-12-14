package com.smartdroides.habilidades;

/**
 * @author hanna
 */
public interface Voador {
    default int valor(){  
        return 10; 
    }
    void voar();

}