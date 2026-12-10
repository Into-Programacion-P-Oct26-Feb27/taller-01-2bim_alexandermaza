/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.problema04;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Problema04 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);

        String nombre;
        String cadenaFinal = "";
        double saldoInicial;
        double saldo;
        double cantidad;
        double totalDepositado = 0;
        double totalRetirado = 0;
        int opcion;
        int contadorConsultas = 0;
        int contadorDepositos = 0;
        int contadorRetiros = 0;

        System.out.println("Ingrese el nombre del cliente:");
        nombre = entrada.nextLine();
        System.out.println("Ingrese el saldo inicial:");
        saldoInicial = entrada.nextDouble();
        saldo = saldoInicial;

        do {
            System.out.println("\nOPERACIONES BANCARIAS\n\n"
                    + "1. Consultar saldo\n"
                    + "2. Depositar dinero\n"
                    + "3. Retirar dinero\n"
                    + "4. Finalizar operaciones\n\n"
                    + "Seleccione una opción:");
            opcion = entrada.nextInt();

            switch (opcion) {
                case 1:
                    System.out.printf("Saldo disponible: $%.2f\n", saldo);
                    contadorConsultas = contadorConsultas + 1;
                    break;
                case 2:
                    System.out.println("Ingrese la cantidad a depositar:");
                    cantidad = entrada.nextDouble();
                    if (cantidad > 0) {
                        saldo = saldo + cantidad;
                        totalDepositado = totalDepositado + cantidad;
                        contadorDepositos = contadorDepositos + 1;
                        System.out.println("Depósito realizado");
                    } else {
                        System.out.println("La cantidad debe ser mayor a cero");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese la cantidad a retirar:");
                    cantidad = entrada.nextDouble();
                    if (cantidad <= 0) {
                        System.out.println("La cantidad debe ser mayor a cero");
                    } else {
                        if (cantidad > saldo) {
                            System.out.println("Saldo insuficiente");
                        } else {
                            saldo = saldo - cantidad;
                            totalRetirado = totalRetirado + cantidad;
                            contadorRetiros = contadorRetiros + 1;
                            System.out.println("Retiro realizado");
                        }
                    }
                    break;
                case 4:
                    System.out.println("Finalizando operaciones...");
                    break;
                default:
                    System.out.println("Opción no válida");
            }
        } while (opcion != 4);

        cadenaFinal = String.format("%s\nREPORTE DE OPERACIONES BANCARIAS\n\n"
                + "Cliente: %s\n"
                + "Saldo inicial: $%.2f\n\n"
                + "Resumen de operaciones:\n\n",
                cadenaFinal, nombre, saldoInicial);

        cadenaFinal = String.format("%sNúmero de consultas de saldo: %d\n"
                + "Número de depósitos: %d\n"
                + "Número de retiros: %d\n",
                cadenaFinal, contadorConsultas, contadorDepositos,
                contadorRetiros);

        cadenaFinal = String.format("%sTotal depositado: $%.2f\n"
                + "Total retirado: $%.2f\n"
                + "Saldo final: $%.2f\n",
                cadenaFinal, totalDepositado, totalRetirado, saldo);

        System.out.printf("%s", cadenaFinal);
    }
}
