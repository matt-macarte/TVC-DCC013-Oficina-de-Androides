package com.smartdroides.main;

import com.smartdroides.almoxarifado.Almoxarifado;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Oficina {

    private List<Android> androides;
    private Almoxarifado almoxarifado;
    private int totalCriados;
    private Scanner leitor;

    public Oficina(Scanner leitor) {

        this.leitor = leitor;
        androides = new ArrayList<>();
        almoxarifado = new Almoxarifado();
        totalCriados = 0;

        // Carrega o estoque inicial
        almoxarifado.carregarEstoque("dados/estoque.csv");
    }

    public void adicionarAndroide(Android androide) {
        androides.add(androide);
        totalCriados++;
    }

    public int getQuantidadeAndroides() {
        return androides.size();
    }

    public int getTotalCriados() {
        return totalCriados;
    }
o
    public Almoxarifado getAlmoxarifado() {
        return almoxarifado;
    }

}
