package edu.marcoariza.shohan.ui;

import java.util.Scanner;

public class Teclado {
    private static final Scanner teclado = new Scanner(System.in);

    // Lee un número entero. Si se escribe otra cosa, muestra un error y vuelve a leer.
    public static int leerNumero() {
        while (!teclado.hasNextInt()) {
            teclado.next();
            System.out.println("Error: debes escribir un número.");
        }
        return teclado.nextInt();
    }
}
