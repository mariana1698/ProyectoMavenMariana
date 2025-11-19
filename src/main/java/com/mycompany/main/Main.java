package com.mycompany.main;

import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // Datos de ejemplo: ventas por día (puedes cambiarlos si quieres)
        int[] ventasDiarias = {120, 80, 150, 200, 90, 60, 175};

        int total = calcularTotal(ventasDiarias);
        double promedio = calcularPromedio(ventasDiarias);
        int maximo = encontrarMaximo(ventasDiarias);

        System.out.println("=== Resumen de ventas semanales ===");
        System.out.println("Ventas por dia: " + Arrays.toString(ventasDiarias));
        System.out.println("Total vendido en la semana: " + total);
        System.out.println("Venta promedio por dia: " + promedio);
        System.out.println("Venta mas alta en un solo dia: " + maximo);
    }

    // Suma todos los valores del arreglo
    private static int calcularTotal(int[] datos) {
        int suma = 0;
        for (int valor : datos) {
            suma += valor;
        }
        return suma;
    }

    // Calcula el promedio a partir del total y la cantidad de datos
    private static double calcularPromedio(int[] datos) {
        if (datos.length == 0) {
            return 0;
        }
        int total = calcularTotal(datos);
        return (double) total / datos.length;
    }

    // Encuentra el valor máximo del arreglo
    private static int encontrarMaximo(int[] datos) {
        if (datos.length == 0) {
            return 0;
        }
        int max = datos[0];
        for (int valor : datos) {
            if (valor > max) {
                max = valor;
            }
        }
        return max;
    }
}
