/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.calculodescuento.java;

/**
 *
 * @author Jairo Mamallacta
 */
public class CalculoDescuentoJava {
    public static double calcularDescuento(double montoTotal, double porcentajeDescuento) {
        double descuento = montoTotal * (porcentajeDescuento / 100);
        double total = montoTotal - descuento;
        return total;
    }
   public static double calcularDescuento(double montoTotal) {
        double descuento = montoTotal * 0.10; 
        double total = montoTotal - descuento;
        return total;
    }

    public static void main(String[] args) {
        double monto1 = 450.0;
        double monto2 = 780.0;
         double total1 = calcularDescuento(monto1);
        double descuento1 = monto1 - total1;
        double total2 = calcularDescuento(monto2, 20);
        double descuento2 = monto2 - total2;
        System.out.println("- Calculo de Descuentos -");
        System.out.println("< Compra 1 ( Una Smart tv) >  :");
        System.out.println("Monto original: $" + monto1);
        System.out.println("Descuento aplicado (10%): $" + descuento1);
        System.out.println("Monto final a pagar: $" + total1);

        System.out.println("\n < Compra 2 (Una Lavadora)> :");
        System.out.println("Monto original: $" + monto2);
        System.out.println("Descuento aplicado (20%): $" + descuento2);
        System.out.println("Monto final a pagar: $" + total2);
    }
    }
