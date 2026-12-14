/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.smartdroides.main;

import com.smartdroides.androides.Android;
import com.smartdroides.androides.Falcao;
import com.smartdroides.oficina.Oficina.ModeloAndroid;

/**
 *
 * @author matt
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Android test = new Falcao("Jorge");
        System.out.println("tipoo: " + test.getClass().getSimpleName() );
        System.out.println("enum: " + ModeloAndroid.FALCAO.toString());
    }
}
