/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problema01;

/**
 *
 * @author ASUS
 */
public class Problema01 {

    public static void main(String[] args) {

        String cadenaFinal = "";
        int suma1 = 0;
        int suma2 = 0;
        int suma3 = 0;
        int suma4 = 0;

        for (int i = 30; i >= 10; i--) {
            cadenaFinal = String.format("%s%d-%d-%d-%d\n",
                    cadenaFinal, i, i * 2, i * 3, i * 4);

            suma1 = suma1 + i;
            suma2 = suma2 + i * 2;
            suma3 = suma3 + i * 3;
            suma4 = suma4 + i * 4;
        }

        cadenaFinal = String.format("%sTotales = %d-%d-%d-%d\n",
                cadenaFinal, suma1, suma2, suma3, suma4);

        System.out.printf("%s", cadenaFinal);
    }
}