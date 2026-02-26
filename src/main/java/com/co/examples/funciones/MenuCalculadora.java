package com.co.examples.funciones;

import java.util.Scanner;

public class MenuCalculadora {

    static Scanner scanner = new Scanner(System.in);
    static char opcion;

    public static void main(String[] args) {
        System.out.println();
        do {
            System.out.println("╔════════════════════════════════════════╗");
            System.out.println("║          Menú de la Calculadora        ║");
            System.out.println("╠══════════════╦═════════════════════════╣");
            System.out.println("║ Opción       ║ Operación               ║");
            System.out.println("╠══════════════╬═════════════════════════╣");
            System.out.println("║ +            ║ Sumar                   ║");
            System.out.println("║ -            ║ Restar                  ║");
            System.out.println("║ *            ║ Multiplicar             ║");
            System.out.println("║ /            ║ Dividir                 ║");
            System.out.println("║ 0            ║ Salir                   ║");
            System.out.println("╠══════════════╬═════════════════════════╣");
            System.out.print("Elige una opción o presione 0 para salir: ");
            opcion = scanner.next().charAt(0);

            switch (opcion) {
                case '+':
                    System.out.println("El resultado es: " + suma());
                    break;
                case '-':
                    System.out.println("El resultado es: " + resta());
                    break;
                case '*':

                    System.out.println("El resultado es: " + multiplicacion());
                    break;
                case '/':
                    System.out.println("El resultado es: " + division());
                    break;
                default:
                    System.out.println("la opcion no es valida " + (opcion = 0));
            }
        }
        while (opcion != 0);
    }

    private static int suma() {
        System.out.println("Ingrese el valor de numero1: ");
        int num1 = scanner.nextInt();
        System.out.println("Ingrese el valor de numero2: ");
        int num2 = scanner.nextInt();
        return num1 + num2;
    }

    private static int resta() {
        System.out.println("Ingrese el valor de numero1: ");
        int num1 = scanner.nextInt();
        System.out.println("Ingrese el valor de numero2: ");
        int num2 = scanner.nextInt();
        return num1 - num2;
    }

    private static int multiplicacion() {
        System.out.println("Ingrese el valor de numero1: ");
        int num1 = scanner.nextInt();
        System.out.println("Ingrese el valor de numero2: ");
        int num2 = scanner.nextInt();
        return num1 * num2;
    }

    private static double division() {
        System.out.println("Ingrese el valor de numero1: ");
        double num1 = scanner.nextDouble();
        System.out.println("Ingrese el valor de numero2: ");
        double num2 = scanner.nextDouble();
        return num1 / num2;
    }

}
