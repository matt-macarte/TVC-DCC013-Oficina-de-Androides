/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.main;

/**
 *
 * @author matt
 */
public abstract class Android {

    private String nome;
    private int idade;
    private int nivel;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;

    public Android(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade) {
        this.nome = nome;
        this.idade = idade;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.bateria = bateria;
        this.lubrificacao = lubrificacao;
        this.estabilidade = estabilidade;
        calcIntegridade();
    }

    private void calcIntegridade() {
        if (bateria == 0 || lubrificacao == 0 || estabilidade == 0) {
            integridade = 0;
        } else {
            integridade = (bateria + lubrificacao + estabilidade) / 3;
        }
    }
    
    private bool estadoIntegridade(){
        
    }
    
    
}
