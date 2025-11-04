//Programa para ver si es par o impar un numero, Javier Euceda

package com.uthprogramacion.par_impar;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Par_Impar {

    private static final Scanner sc = new Scanner(System.in);

    // Función para ingresar un número válido
    public static int ingresarNumero() {
        while (true) {
            try {
                System.out.print("Ingrese un número entero: ");
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Error: Debe ingresar un número válido.");
                sc.next(); // limpiar entrada inválida
            }
        }
    }

    // Función para determinar si un número es par
    public static boolean esPar(int numero) {
        return numero % 2 == 0;
    }

    // Función principal
    public static void main(String[] args) {
        System.out.println("=== Programa para determinar si un número es par o impar ===");

        int numero = ingresarNumero();
        boolean par = esPar(numero);

        if (par) {
            System.out.println("El número " + numero + " es PAR.");
        } else {
            System.out.println("El número " + numero + " es IMPAR.");
        }

        System.out.println("=== Fin del programa ===");
        sc.close();
    }
}
