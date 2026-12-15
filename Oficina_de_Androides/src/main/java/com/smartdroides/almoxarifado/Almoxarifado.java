
package com.smartdroides.almoxarifado;

import java.util.EnumMap;
import java.util.List;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;

public class Almoxarifado {

    private EnumMap<Insumo, Integer> estoque;

    public Almoxarifado() {
        estoque = new EnumMap<>(Insumo.class);

        for (Insumo insumo : Insumo.values()) {
            estoque.put(insumo, 0);
        }
    }

    public int getQuantidade(Insumo insumo) {
        return estoque.get(insumo);
    }
    
    public void definirQuantidade(Insumo insumo, int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("Quantidade não pode ser negativa.");
        }
        estoque.put(insumo, quantidade);
    }
    
    public void exibirEstoque() {
        System.out.println("\nEstoque de Insumos do Almoxarifado:");
        
        System.out.println("1. Óleo Sintético Leve        = " + estoque.get(Insumo.OLEO_SINTETICO));
        System.out.println("2. Óleo de Aviação            = " + estoque.get(Insumo.OLEO_AVIACAO));
        System.out.println("3. Lubrificante de Grafite    = " + estoque.get(Insumo.LUBRIFICANTE_GRAFITE));
        System.out.println("4. Óleo de Silicone           = " + estoque.get(Insumo.OLEO_SILICONE));
        System.out.println("5. Graxa de Lítio             = " + estoque.get(Insumo.GRAXA_LITIO));
        System.out.println("6. Graxa de Alta Pressão      = " + estoque.get(Insumo.GRAXA_ALTA_PRESSAO));
        System.out.println("7. Kit de Manutenção Completo = " + estoque.get(Insumo.KIT_MANUTENCAO));
    }

    public void retirar(Insumo insumo) {
        int quantidade = estoque.get(insumo);

        if (estoque.get(insumo) <= 0 || !estoque.containsKey(insumo)) {
            throw new IndexOutOfBoundsException ("Não há esse insumo no estoque!");
        }

        estoque.put(insumo, quantidade - 1);
        
    }

    public void repor() {
        for (Insumo insumo : Insumo.values()) {
            int quantidade = estoque.get(insumo);

            if (quantidade < 3) {
                estoque.put(insumo, quantidade + 5);
            }
        }
    }

    public void carregarEstoque(String caminho) {
        try {
            List<String> linhas = Files.readAllLines(Path.of(caminho));

            for (int i = 1; i < linhas.size(); i++) {
                String[] dados = linhas.get(i).split(";", -1);

                try {
                    if (dados.length != 2) {
                        throw new IllegalArgumentException(
                            "Quantidade de colunas inválida."
                        );
                    }

                    Insumo insumo = Insumo.valueOf(dados[0].trim());
                    int quantidade = Integer.parseInt(dados[1].trim());

                    if (quantidade < 0) {
                        throw new IllegalArgumentException(
                            "Quantidade negativa."
                        );
                    }

                    estoque.put(insumo, quantidade);

                } catch (IllegalArgumentException e) {
                    System.out.println(
                        "Linha " + (i + 1) + " ignorada: " + e.getMessage()
                    );
                }
            }

        } catch (IOException e) {
            System.out.println(
                "Não foi possível carregar o estoque: " + e.getMessage()
            );
        }
    }
}

