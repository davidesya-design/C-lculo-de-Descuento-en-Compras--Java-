/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento;

import java.util.Scanner;

public class CalculoDescuento {

    // Método con porcentaje perzonalizado
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        return montoTotal * (porcentajeDescuento / 100);
    }

    // Método con 10%
    public static double calcularDescuento(double montoTotal) {
        return montoTotal * 0.50; //resuso la variable y la multiplico por 0.10 para el descuento
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== Calculo de Descuento===");
        System.out.print("Ingrese el monto total de la compra: ");
        double montoTotal = sc.nextDouble();

        // escuento 10%
        double descuento1 = calcularDescuento(montoTotal); 
        double montoFinal1 = montoTotal - descuento1;

        System.out.println("\nCompra con 10% de descuento:");
        System.out.println("Total: $" + montoTotal);
        System.out.println("Descuento: $" + descuento1);
        System.out.println("Monto final a pagar: $" + montoFinal1);

        //escuento ingresado por el usuario
        System.out.print("\nIngrese porcentaje de descuento perzonaliado: ");
        double porcentaje = sc.nextDouble();

        double descuento2 = calcularDescuento(montoTotal, porcentaje);
        double montoFinal2 = montoTotal - descuento2;

        System.out.println("\nCompra con descuento personalizado:");
        System.out.println("Total: $" + montoTotal);
        System.out.println("Descuento aplicado (" + porcentaje + "%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + montoFinal2);
 //hace que cierre el scaner yep si eso
    }
}