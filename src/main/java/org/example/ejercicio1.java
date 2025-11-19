package org.example;

public class ejercicio1 {
    public static void main(String[] args) {

        int suma = 0;
        int limite = 1000;

        for (int i = 1; i < limite; i++) {

            if (i % 3 == 0 || i % 5 == 0) {

                suma = suma + i;
            }
        }
        System.out.println("La suma de los múltiplos de 3 y 5 hasta 1000 es: " + suma);
    }
}
