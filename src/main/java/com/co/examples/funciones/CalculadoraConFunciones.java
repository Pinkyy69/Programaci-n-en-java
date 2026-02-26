package com.co.examples.funciones;

public class CalculadoraConFunciones {

    public static void main(String[] args) {
        System.out.println("el resultado de la suma es: " + suma(20, 30));
        System.out.println("el resultado de la resta es: " + resta(20, 30));
        System.out.println("el resultado de la multiplicacion es: " + multiplicacion(20, 30));
        System.out.println("el resultado de la division es : " + division(20, 30));
    }

    private static int suma(int a, int b){
        return a + b;
    }

    private static int resta(int a, int b){
        return a - b;
    }

    private static int multiplicacion(int a, int b){
        return a * b;
    }

    private static double division(int a, int b){
        return (double) a / b;
    }

}
