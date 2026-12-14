///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
// */
//
///**
// *
// * @author janin
// */
//package arquivos;
//
//import almoxarifado.Insumo;
//
//import java.util.AbstractMap;
//import java.util.EnumSet;
//import java.util.Map;
//import java.util.Set;
//
//
//public class LeitorEstoque extends LeitorCsv<Map.Entry<Insumo, Integer>> {
//
//    private final Set<Insumo> jaLidos = EnumSet.noneOf(Insumo.class);
//
//    @Override
//    protected int getNumeroColunas() {
//        return 2;
//    }
//
//    @Override
//    protected void aoIniciar() {
//        jaLidos.clear();
//    }
//
//    @Override
//    protected Map.Entry<Insumo, Integer> converter(String[] campos) throws LinhaInvalidaException {
//        Insumo insumo = lerEnum(Insumo.class, campos[0], "insumo");
//        int quantidade = lerInteiro(campos[1], "quantidade", 0, Integer.MAX_VALUE);
//        if (!jaLidos.add(insumo)) {
//            throw new LinhaInvalidaException("insumo repetido: " + insumo + " (mantida a primeira ocorrência)");
//        }
//        return new AbstractMap.SimpleImmutableEntry<>(insumo, quantidade);
//    }
//}
