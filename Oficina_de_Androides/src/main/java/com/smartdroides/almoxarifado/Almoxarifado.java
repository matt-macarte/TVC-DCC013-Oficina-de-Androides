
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

    public boolean retirar(Insumo insumo) {
        int quantidade = estoque.get(insumo);

        if (quantidade <= 0) {
            System.out.println("Não há esse insumo no estoque!");
            return false;
        }

        estoque.put(insumo, quantidade - 1);
        return true;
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

