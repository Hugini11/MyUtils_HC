/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.example.myutils;

public class MyUtils {

    public static boolean esTraspas(int any) {
        return (any % 4 == 0 && any % 100 != 0) || (any % 400 == 0);
        // Comentari, esteu a 2n curs, si escriviu un if aquí plantejeu passar-vos a cures auxiliars d'infermeria..
    }

    public static boolean esPrimer(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    public static long factorial(int n) {
        if (n < 0) throw new IllegalArgumentException("n ha de ser >= 0");
        long res = 1;
        for (int i = 2; i <= n; i++) res *= i;
        return res;
        // Recursivament és més elegant pero així és millor. Comentari afegit per fer justificar un commit
    }
        
    public static String invertirCadena(String cadena) {
        String invertida = "";
        for (int i = cadena.length() - 1; i >= 0; i--) {
            invertida += cadena.charAt(i);
        }
        return invertida;
    }

    // 2️⃣ Extraer el máximo de un array
    public static int extreureMaxim(int[] array) {
        int max = array[0];
        for (int i = 1; i < array.length; i++) {
            if (array[i] > max) {
                max = array[i];
            }
        }
        return max;
    }

    // ️⃣ Sumar los dígitos de un número
    public static int sumarDigits(int numero) {
        int suma = 0;
        while (numero > 0) {
            suma += numero % 10;  // Añade el último dígito
            numero /= 10;          // Elimina el último dígito
        }
        return suma;
    }

    // ️⃣ Encontrar el número primo más próximo (por exceso)
    public static int properPrimer(int numero) {
        int siguiente = numero + 1;
        while (!esPrimo(siguiente)) {
            siguiente++;
        }
        return siguiente;
    }

    // Método auxiliar para comprobar si un número es primo
    private static boolean esPrimo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    // Ejemplo de uso
    public static void main(String[] args) {
        System.out.println(invertirCadena("Hola"));        // aloH
        System.out.println(extreureMaxim(new int[]{3, 7, 1, 9})); // 9
        System.out.println(sumarDigits(1234));             // 10
        System.out.println(properPrimer(20));
    }
}

