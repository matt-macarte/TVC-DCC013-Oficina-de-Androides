package com.smartdroides.habilidades;

/**
 * @author hanna
 */
public interface AutoDidata {
    default int valor(){  
        return 30; 
    }
    void aprenderPorReforco();
}