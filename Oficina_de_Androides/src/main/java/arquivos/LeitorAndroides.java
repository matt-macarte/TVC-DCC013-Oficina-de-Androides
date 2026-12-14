///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//
//
///**
// *
// * @author janin
// */
//package arquivos;
//
//import androide.Androide;
//import androide.ModeloAndroide;
//
//
//public class LeitorAndroides extends LeitorCsv<Androide> {
//
//    private static final int LIMITE_MINIMO = 0;
//    private static final int LIMITE_MAXIMO = 99;
//
//    private final FabricaAndroide fabrica;
//
//    public LeitorAndroides(FabricaAndroide fabrica) {
//        this.fabrica = fabrica;
//    }
//
//    @Override
//    protected int getNumeroColunas() {
//        return 8;
//    }
//
//    @Override
//    protected Androide converter(String[] campos) throws LinhaInvalidaException {
//        ModeloAndroide modelo = lerEnum(ModeloAndroide.class, campos[0], "modelo");
//        String nome = campos[1];
//        if (nome.isEmpty()) {
//            throw new LinhaInvalidaException("nome vazio");
//        }
//        int idade = lerInteiro(campos[2], "idade", 0, Integer.MAX_VALUE);
//        int nivel = lerInteiro(campos[3], "nivel", LIMITE_MINIMO, LIMITE_MAXIMO);
//        int experiencia = lerInteiro(campos[4], "experiencia", LIMITE_MINIMO, LIMITE_MAXIMO);
//        int bateria = lerInteiro(campos[5], "bateria", LIMITE_MINIMO, LIMITE_MAXIMO);
//        int lubrificacao = lerInteiro(campos[6], "lubrificacao", LIMITE_MINIMO, LIMITE_MAXIMO);
//        int estabilidade = lerInteiro(campos[7], "estabilidade", LIMITE_MINIMO, LIMITE_MAXIMO);
//
//        try {
//            return fabrica.criar(modelo, nome, idade, nivel, experiencia, bateria, lubrificacao,
//                    estabilidade);
//        } catch (IllegalArgumentException e) {
//            throw new LinhaInvalidaException("dados rejeitados pelo androide: " + e.getMessage());
//        }
//    }
//}