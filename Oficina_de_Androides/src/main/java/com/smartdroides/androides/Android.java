/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.smartdroides.androides;

import com.smartdroides.almoxarifado.Insumo;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 *
 * @author matt
 */
public abstract class Android {

    enum EstadoBateria {
        BAIXA,
        CARREGADO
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

    public enum Atividade {
        TREINAR, MAPEAR, DIAGNOSTICAR, DISPUTAR, CARREGAR, LUBRIFICAR,
        VOAR, PROJETAR_HOLOGRAMA, SUBMERGIR, AUTO_REPARAR, APRENDER_REFORCO
    }

    public enum Atributo {
        EXPERIENCIA,
        BATERIA,
        LUBRIFICACAO,
        ESTABILIDADE,
        INTEGRIDADE
    }

    private Map<Atividade, Map<Atributo, Integer>> modificadoresBase;
    private Map<Atividade, Map<Atributo, Integer>> modificadores;
    private Map<Atributo, Integer> desgaste;
    private Set<Insumo> insumosCompativeis;

    private final String nome;
    private final int idade;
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
    protected Boolean podeCarregar = true;

    // cadastro manual
    protected Android(String nome, Map<Atividade, Map<Atributo, Integer>> modificadores,
                      Map<Atributo, Integer> desgaste, Set<Insumo> insumosCompativeis) {
        this(nome, 0, 0, 0, 80, 80, 80, modificadores, desgaste, insumosCompativeis);
    }

    // Construtor completo (usado na leitura/importação de CSV)
    protected Android(String nome, int idade, int nivel, int experiencia,
                      int bateria, int lubrificacao, int estabilidade,
                      Map<Atividade, Map<Atributo, Integer>> modificadores,
                      Map<Atributo, Integer> desgaste, Set<Insumo> insumosCompativeis) {
        this.nome = nome;
        this.idade = idade;
        this.nivel = nivel;
        this.experiencia = experiencia;
        this.bateria = bateria;
        this.lubrificacao = lubrificacao;
        this.estabilidade = estabilidade;
        calcIntegridade();
        this.modificadoresBase = modificadores;
        this.modificadores = copiarModificadores(modificadores);
        this.desgaste = desgaste;
        this.insumosCompativeis = insumosCompativeis;

        if (this.nivel > 0) {
            modificadoresNivel();
            if (this.nivel % 15 == 0) {
                this.podeCompetir = true;
            }
        }
        atualizarEstados();
    }

    public int getIdade() { return idade; }
    public int getNivel() { return nivel; }
    public int getExperiencia() { return experiencia; }
    public int getBateria() { return bateria; }
    public int getLubrificacao() { return lubrificacao; }
    public int getEstabilidade() { return estabilidade; }
    public int getIntegridade() { return integridade; }
    public String getNome() { return nome; }

    

    public boolean estaAtivo() {
        atualizarEstados();
        if (eIntegridade == EstadoIntegridade.DESATIVADO) {
            return false;
        } else {
            return true;
        }
    }

    private Map<Atividade, Map<Atributo, Integer>> copiarModificadores(
            Map<Atividade, Map<Atributo, Integer>> origem) {
        Map<Atividade, Map<Atributo, Integer>> copia = new HashMap<>();
        for (var entry : origem.entrySet()) {
            copia.put(entry.getKey(), new HashMap<>(entry.getValue()));
        }
        return copia;
    }

    private void calcIntegridade() {
        if (bateria == 0 || lubrificacao == 0 || estabilidade == 0) {
            integridade = 0;
        } else {
            integridade = (bateria + lubrificacao + estabilidade) / 3;
        }
    }

    protected int getAtributo(Atributo qual) {
        switch (qual) {

            case Atributo.EXPERIENCIA -> {
                return experiencia;
            }
            case Atributo.BATERIA -> {
                return bateria;
            }
            case Atributo.LUBRIFICACAO -> {
                return lubrificacao;
            }
            case Atributo.ESTABILIDADE -> {
                return estabilidade;
            }
            case Atributo.INTEGRIDADE -> {
                return integridade;
            }
        }

        return 0;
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
            eBateria = EstadoBateria.CARREGADO;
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

    // tempo
    public void desgasteDoTempo() {
        mudarAtributo(Atributo.BATERIA, desgaste.get(Atributo.BATERIA));
        mudarAtributo(Atributo.LUBRIFICACAO, desgaste.get(Atributo.LUBRIFICACAO));
        mudarAtributo(Atributo.ESTABILIDADE, desgaste.get(Atributo.ESTABILIDADE));
    }

    // modificacoes
    protected void mudarAtributo(Atributo atributo, Integer valor) {
        switch (atributo) {
            case Atributo.BATERIA -> {
                if ((bateria + valor) >= 100) {
                    bateria = 99;
                } else if ((bateria + valor) < 0) {
                    bateria = 0;
                } else {
                    bateria += valor;
                }
            }
            case Atributo.EXPERIENCIA -> {
                if (nivel == 99 && experiencia + valor >= 100) {
                    experiencia = 99;
                } else if (valor <= 0) {
                    break;
                } else if ((experiencia + valor) >= 100) {
                    experiencia = experiencia + valor - 100;
                    atualizarFirmware();
                } else {
                    experiencia += valor;
                }
            }
            case Atributo.LUBRIFICACAO -> {
                if ((lubrificacao + valor) >= 100) {
                    lubrificacao = 99;
                } else if ((lubrificacao + valor) < 0) {
                    lubrificacao = 0;
                } else {
                    lubrificacao += valor;
                }
            }
            case Atributo.ESTABILIDADE -> {
                if ((estabilidade + valor) >= 100) {
                    estabilidade = 99;
                } else if ((estabilidade + valor) < 0) {
                    estabilidade = 0;
                } else {
                    estabilidade += valor;
                }
            }
            default ->
                throw new AssertionError(atributo.name());

        }

        if (bateria == 0 || lubrificacao == 0 || estabilidade == 0) {
            integridade = 0;
        }

        atualizarEstados();
    }

    // exibicoes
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

    // atualizar nivel
    protected abstract void subirNivel();

    private void modificadoresNivel() {
        int mod = nivel / 10;

        for (var entryAtividade : modificadoresBase.entrySet()) {
            Atividade atividade = entryAtividade.getKey();
            Map<Atributo, Integer> mapaBase = entryAtividade.getValue();
            Map<Atributo, Integer> mapaAtual = modificadores.get(atividade);

            for (var entryAtributo : mapaBase.entrySet()) {
                Atributo atributo = entryAtributo.getKey();
                int valorBase = entryAtributo.getValue();
                int novoValor;

                if (atributo == Atributo.EXPERIENCIA) {
                    novoValor = Math.max(0, valorBase - mod);
                } else {
                    novoValor = valorBase + mod;
                }

                mapaAtual.put(atributo, novoValor);
            }
        }
    }

    private void atualizarFirmware() {
        nivel++;
        modificadoresNivel();
        subirNivel();
        podeCompetir = true;
    }

    // ATIVIDADES
    public final void treinarNoCircuito() {
        if (integridade > 40 && bateria >= 20 && lubrificacao >= 20) {
            mudarAtributo(Atributo.EXPERIENCIA, (modificadores.get(Atividade.TREINAR).get(Atributo.EXPERIENCIA)));
            mudarAtributo(Atributo.BATERIA, (modificadores.get(Atividade.TREINAR).get(Atributo.BATERIA)));
            mudarAtributo(Atributo.LUBRIFICACAO, (modificadores.get(Atividade.TREINAR).get(Atributo.LUBRIFICACAO)));
            System.out.println("SUCESSO: " + nome + " treinou no circuito.");

            podeCarregar = true;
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
            mudarAtributo(Atributo.EXPERIENCIA, (modificadores.get(Atividade.MAPEAR).get(Atributo.EXPERIENCIA)));
            mudarAtributo(Atributo.BATERIA, (modificadores.get(Atividade.MAPEAR).get(Atributo.BATERIA)));
            mudarAtributo(Atributo.LUBRIFICACAO, (modificadores.get(Atividade.MAPEAR).get(Atributo.LUBRIFICACAO)));
            mudarAtributo(Atributo.ESTABILIDADE, (modificadores.get(Atividade.MAPEAR).get(Atributo.ESTABILIDADE)));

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
            mudarAtributo(Atributo.BATERIA, (modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.BATERIA)));
            mudarAtributo(Atributo.LUBRIFICACAO, (modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.LUBRIFICACAO)));
            mudarAtributo(Atributo.ESTABILIDADE, (modificadores.get(Atividade.DIAGNOSTICAR).get(Atributo.ESTABILIDADE)));
            System.out.println("SUCESSO: " + nome + " executou o diagnóstico.");
            podeCarregar = true;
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

    public final void lubrificar(Insumo insumo) {
        if (integridade > 0 && lubrificacao < 90 && insumosCompativeis.contains(insumo)) {
            mudarAtributo(Atributo.LUBRIFICACAO, insumo.getAumentoLubrificacao());
            System.out.println("SUCESSO: " + nome + " foi lubrificado.");
            podeCarregar = true;

            return;
        }

        if (integridade == 0) {
            System.out.println("ERRO: Integridade igual 0.");
        }
        if (lubrificacao > 90) {
            System.out.println("ERRO: Lubrificaçao maior que 90.");
        }
        if (insumosCompativeis.contains(insumo) == false) {
            System.out.println("Insumo " + insumo + " incompatível com " + nome);
        }

        System.out.println("Android incapaz de lubrificar.");
    }

    public final void carregar() {
        if (!podeCarregar) {
            return;
        } else {
            mudarAtributo(Atributo.BATERIA, modificadores.get(Atividade.CARREGAR).get(Atributo.BATERIA));
            System.out.println("SUCESSO: " + nome + " foi recarregado.");
            podeCarregar = false;
        }
    }

    public final void disputarCompeticao() {
        if (podeCompetir == false || nivel % 15 != 0 || nivel == 0) {
            System.out.println("ERRO: Competiçao nao disponível.");
            return;
        }

        if (integridade > 40 && bateria >= 50 && lubrificacao >= 50) {
            mudarAtributo(Atributo.EXPERIENCIA, (modificadores.get(Atividade.DISPUTAR).get(Atributo.EXPERIENCIA)));
            mudarAtributo(Atributo.BATERIA, (modificadores.get(Atividade.DISPUTAR).get(Atributo.BATERIA)));
            mudarAtributo(Atributo.LUBRIFICACAO, (modificadores.get(Atividade.DISPUTAR).get(Atributo.LUBRIFICACAO)));
            mudarAtributo(Atributo.ESTABILIDADE, (modificadores.get(Atividade.DISPUTAR).get(Atributo.ESTABILIDADE)));
            podeCompetir = false;
            System.out.println("SUCESSO: " + nome + " disputou uma competiçao.");
            podeCarregar = true;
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

}
