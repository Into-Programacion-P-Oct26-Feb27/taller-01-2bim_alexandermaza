/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problema02;

/**
 *
 * @author ASUS
 */
public class Problema02 {

    public static void main(String[] args) {

        String cadenaFinal = "";
        double fahrenheit = 20;
        double celsius;

        for (int i = 0; i <= 20; i++) {
            celsius = (fahrenheit - 32) * 5 / 9;

            cadenaFinal = String.format("%sOperación(%d) Fahrenheit: %.2f "
                    + "===> Celcius: %.2f\n",
                    cadenaFinal, i, fahrenheit, celsius);

            fahrenheit = fahrenheit + 4;
        }

        System.out.printf("%s", cadenaFinal);
    }
}