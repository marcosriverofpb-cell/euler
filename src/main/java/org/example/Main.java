package org.example;
public class Main {
    public static void main(String[] args) {
        int numeromaximo = 603000;
        long suma = 0;
        int i = 1;
        while (i <= numeromaximo) {
            long cuadrado = (long) i * i;
            suma = suma + cuadrado;
            i= i + 2;
        }
        System.out.println("La suma de los cuadrados impares entre 1 y  " + numeromaximo + " es: " + suma);
    }
}
