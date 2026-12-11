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

    // funcoes abstratas
    protected abstract void atualizarModificadores();

    protected abstract void atualizarFirmware();

    // atividades
    public final void treinarNoCircuito() {
        if (integridade > 40 && bateria >= 20 && lubrificacao >= 20) {
            execTreino();
            return;
        }

        if (integridade <= 40) {
            System.out.println("ERRO: Integridade menor ou igual a 40.");
        }
        if (bateria < 20) {
            System.out.println("ERRO: Bateria menor que 20.");
        }
        if (lubrificacao < 20) {
            System.out.println("ERRO: Lubrificaçao menor que 20.");
        }
        System.out.println("Android incapaz de treinar no circuito.");
    }

    public final void mapearSetor() {
        if (integridade > 20 && bateria >= 15 && lubrificacao >= 15) {
            execMapeamento();
            return;
        }

        if (integridade <= 20) {
            System.out.println("ERRO: Integridade menor ou igual a 20.");
        }
        if (bateria < 15) {
            System.out.println("ERRO: Bateria menor que 15.");
        }
        if (lubrificacao < 15) {
            System.out.println("ERRO: Lubrificaçao menor que 15.");
        }

        System.out.println("Android incapaz de mapear setor.");
    }

    public final void executarDiagnostico() {
        if (integridade > 20 && bateria >= 50 && lubrificacao >= 50) {
            execDiagnostico();
            return;
        }

        if (integridade <= 20) {
            System.out.println("ERRO: Integridade menor ou igual a 20.");
        }
        if (bateria < 50) {
            System.out.println("ERRO: Bateria menor que 50.");
        }
        if (lubrificacao < 50) {
            System.out.println("ERRO: Lubrificaçao menor que 50.");
        }

        System.out.println("Android incapaz de executar diagnostico.");
    }

    public final void lubrificar(String insumo) {
        if (integridade > 0 && lubrificacao < 90 && verificarInsumoCompativel(insumo) == true) {
            execLubrificacao();
            return;
        }

        if (integridade == 0) {
            System.out.println("ERRO: Integridade igual 0.");
        }
        if (lubrificacao > 90) {
            System.out.println("ERRO: Lubrificaçao maior que 90.");
        }
        if(verificarInsumoCompativel(insumo) == false){
            System.out.println("Insumo " + insumo + " incompatível com " + nome);
        }

        System.out.println("Android incapaz de lubrificar.");
    }

    protected abstract void execTreino();

    protected abstract void execMapeamento();

    protected abstract void execDiagnostico();

    protected abstract void execLubrificacao();

    protected abstract boolean verificarInsumoCompativel(String insumo);

}
