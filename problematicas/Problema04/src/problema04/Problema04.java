/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package problema04;

/**
 *
 * @author SALASC
 */
public class Problema04 {
    public static void main(String[] args) {
        int contador = 1;
        int limite = 8;
        int numerador = 1;
        int denominador = 1;
        double suma = 0;
        String cadena = "";
        String signo;

        while (contador <= limite) {
            if (contador % 2 == 1) {
                signo = "+";
                suma = suma + ((double) numerador / denominador);
            } else {
                signo = "-";
                suma = suma - ((double) numerador / denominador);
            }

            if (contador == 1) {
                cadena = String.format("%s%d/%d", cadena, numerador, denominador);
            } else {
                cadena = String.format("%s %s %d/%d", cadena, signo, numerador, denominador);
            }

            denominador = denominador + 2;
            contador = contador + 1;
        }

        cadena = String.format("%s = %.4f", cadena, suma);
        System.out.println(cadena);
    }
}