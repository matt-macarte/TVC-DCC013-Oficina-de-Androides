package com.smartdroides.habilidades;

/**
 * @author hanna
 */
public interface Submersivel {
    default int valor(){  
        return 10; 
    }
    void projetarHolograma();
}