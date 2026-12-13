/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.main;

import java.util.HashMap;
import java.util.Map;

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

    enum Atividade {
        TREINAR,
        MAPEAR,
        DIAGNOSTICAR,
        DISPUTAR
    }

    enum Atributo {
        EXPERIENCIA,
        BATERIA,
        LUBRIFICACAO,
        ESTABILIDADE
    }

    private Map<Atividade, Map<Atributo, Integer>> modificadores;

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

    private Boolean podeCompetir = false;

    protected Android(String nome, int idade, int nivel, int experiencia, int bateria, int lubrificacao, int estabilidade, Map<Atividade, Map<Atributo, Integer>> modificadores) {
        this.nome = nome;
        this.idade = idade;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.bateria = bateria;
        this.lubrificacao = lubrificacao;
        this.estabilidade = estabilidade;
        calcIntegridade();
        this.modificadores = modificadores;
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
            experiencia += modificadores.get(Atividade.TREINAR).get(Atributo.EXPERIENCIA);
            bateria -= modificadores.get(Atividade.TREINAR).get(Atributo.BATERIA);
            lubrificacao -= modificadores.get(Atividade.TREINAR).get(Atributo.LUBRIFICACAO);
            System.out.println("SUCESSO: " + nome + " treinou no circuito.");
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
            experiencia += modificadores.get(Atividade.MAPEAR).get(Atributo.EXPERIENCIA);
            bateria -= modificadores.get(Atividade.MAPEAR).get(Atributo.BATERIA);
            lubrificacao -= modificadores.get(Atividade.MAPEAR).get(Atributo.LUBRIFICACAO);
            estabilidade -= modificadores.get(Atividade.MAPEAR).get(Atributo.ESTABILIDADE);
            System.out.println("SUCESSO: " + nome + " mapeou o setor.");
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
            estabilidade -= modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.ESTABILIDADE);
            bateria -= modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.BATERIA);
            lubrificacao -= modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.LUBRIFICACAO);
            System.out.println("SUCESSO: " + nome + " executou o diagnóstico.");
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
            //execLubrificacao();
            System.out.println("SUCESSO: " + nome + " foi lubrificado.");
            return;
        }

        if (integridade == 0) {
            System.out.println("ERRO: Integridade igual 0.");
        }
        if (lubrificacao > 90) {
            System.out.println("ERRO: Lubrificaçao maior que 90.");
        }
        if (verificarInsumoCompativel(insumo) == false) {
            System.out.println("Insumo " + insumo + " incompatível com " + nome);
        }

        System.out.println("Android incapaz de lubrificar.");
    }

    public final void disputarCompeticao() {
        if (podeCompetir == false) {
            System.out.println("ERRO: Competiçao nao disponível.");
            return;
        }

        if (integridade > 40 && bateria >= 50 && lubrificacao >= 50) {
            experiencia += modificadores.get(Atividade.DISPUTAR).get(Atributo.EXPERIENCIA);
            bateria -= modificadores.get(Atividade.DISPUTAR).get(Atributo.BATERIA);
            lubrificacao -= modificadores.get(Atividade.DISPUTAR).get(Atributo.LUBRIFICACAO);
            estabilidade -= modificadores.get(Atividade.DISPUTAR).get(Atributo.ESTABILIDADE);
            podeCompetir = false;
            System.out.println("SUCESSO: " + nome + " disputou uma competiçao.");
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

        System.out.println("Android incapaz de competir. Açao cancelada.");
    }

    protected abstract boolean verificarInsumoCompativel(String insumo);

}
