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

    enum EstadoBateria {
        BAIXA,
        CAREGADO
    }

    enum EstadoIntegridade {
        OPERACIONAL,
        ATENCAO,
        CRITICO,
        DESATIVADO
    }

    enum EstadoLubrificacao {
        RESSECADO,
        LUBRIFICADO
    }

    enum EstadoEstabilidade {
        ESTAVEL,
        INSTAVEL
    }

    private String nome;
    private int idade;
    private int nivel;
    private int experiencia;
    private int bateria;
    private int lubrificacao;
    private int estabilidade;
    private int integridade;
    private EstadoBateria eBateria;
    private EstadoLubrificacao eLubrificacao;
    private EstadoEstabilidade eEstabilidade;
    private EstadoIntegridade eIntegridade;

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

    private void atualizarEstados() {
        if (integridade > 70) {
            eIntegridade = EstadoIntegridade.OPERACIONAL;
        } else if (integridade >= 40 && integridade <= 70) {
            eIntegridade = EstadoIntegridade.ATENCAO;
        } else if (integridade > 0 && integridade < 40) {
            eIntegridade = EstadoIntegridade.CRITICO;
        } else if (integridade == 0) {
            eIntegridade = EstadoIntegridade.DESATIVADO;
        }

        if (bateria >= 50) {
            eBateria = EstadoBateria.CAREGADO;
        } else if (bateria < 50) {
            eBateria = EstadoBateria.BAIXA;
        }

        if (lubrificacao >= 50) {
            eLubrificacao = EstadoLubrificacao.LUBRIFICADO;
        } else if (lubrificacao < 50) {
            eLubrificacao = EstadoLubrificacao.RESSECADO;
        }

        if (estabilidade >= 50) {
            eEstabilidade = EstadoEstabilidade.ESTAVEL;
        } else if (estabilidade < 50) {
            eEstabilidade = EstadoEstabilidade.INSTAVEL;
        }
    }
    
    public void exibirInformacoes() {
        System.out.println("Informações atuais do Android " + nome + ":");
        System.out.println("Integridade: " + integridade);
        System.out.println("Bateria: " + bateria);
        System.out.println("Lubrificação: " + lubrificacao);
        System.out.println("Estabilidade: " + estabilidade);
    }

    public void exibirEstadoAtual() {
        atualizarEstados();
        System.out.println("Estados atuais do Android " + nome + ":");
        System.out.println("Integridade: " + eIntegridade);
        System.out.println("Bateria: " + eBateria);
        System.out.println("Lubrificação: " + eLubrificacao);
        System.out.println("Estabilidade: " + eEstabilidade);
    }

    public void exibirEstadoBateria() {
        System.out.println("Bateria: " + eBateria);
    }

    public void exibirEstadoLubrificacao() {
        System.out.println("Lubrificação: " + eLubrificacao);
    }

    public void exibirEstadoIntegridade() {
        System.out.println("Integridade: " + eIntegridade);
    }

    public void exibirEstadoEstabilidade() {
        System.out.println("Estabilidade: " + eEstabilidade);
    }
}
