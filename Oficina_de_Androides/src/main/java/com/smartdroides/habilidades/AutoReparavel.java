package com.smartdroides.habilidades;

/**
 * @author hanna
 */
public interface AutoReparavel {
    default int valor(){  
        return 30; 
    }
    void executarAutoReparo();
}