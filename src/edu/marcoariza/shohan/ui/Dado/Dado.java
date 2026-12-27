package edu.marcoariza.shohan.ui.Dado;

import java.util.Scanner;

public class Dado {
    public static int lanzarDado() {
        return (int) (Math.random() * 6) + 1;
    }
    public static void dibujarUno() {
        System.out.println("-------");
        System.out.println("|     |");
        System.out.println("|  *  |");
        System.out.println("|     |");
        System.out.println("-------");
    }
    public static void dibujarDos() {
        System.out.println("-------");
        System.out.println("|*    |");
        System.out.println("|     |");
        System.out.println("|    *|");
        System.out.println("-------");
    }
    public static void dibujarTres() {
        System.out.println("-------");
        System.out.println("|*    |");
        System.out.println("|  *  |");
        System.out.println("|    *|");
        System.out.println("-------");
    }
    public static void dibujarCuatro() {
        System.out.println("-------");
        System.out.println("|*   *|");
        System.out.println("|     |");
        System.out.println("|*   *|");
        System.out.println("-------");
    }
    public static void dibujarCinco() {
        System.out.println("-------");
        System.out.println("|*   *|");
        System.out.println("|  *  |");
        System.out.println("|*   *|");
        System.out.println("-------");
    }
    public static void dibujarSeis() {
        System.out.println("-------");
        System.out.println("|*   *|");
        System.out.println("|*   *|");
        System.out.println("|*   *|");
        System.out.println("-------");
    }
    public static void dibujarDado(int cara) {
        switch (cara) {
            case 1:
                dibujarUno();
                break;
            case 2:
                dibujarDos();
                break;
            case 3:
                dibujarTres();
                break;
            case 4: dibujarCuatro();
                break;
            case 5:
                dibujarCinco();
                break;
            case 6:
                dibujarSeis();
                break;
            default:
                System.out.println("Número no válido (debe ser del 1 al 6)");
        }
    }

    public static String CHOoHAN(int numero){
        return numero % 2 == 0 ? "CHO" : "HAN";
    }

    public static String lanzarDosDados() {
        int dado1 = lanzarDado();
        int dado2 = lanzarDado();

        System.out.println("Primer dado: " + dado1);
        dibujarDado(dado1);
        System.out.println("Segundo dado: " + dado2);
        dibujarDado(dado2);

        return CHOoHAN(dado1 + dado2);
    }

    public static String pedirApuesta() {
        String salida = "";
        boolean repetir = true;
        while (repetir) {
            System.out.println("Elige: [1] CHO o [2] HAN");
            int opcion = new Scanner(System.in).nextInt();
            if (opcion == 1) {
                salida = "CHO";
                repetir = false;
            } else if (opcion == 2) {
                salida = "HAN";
                repetir = false;
            } else {
                System.out.println("Error: opción no válida.");
            }
        }
        return salida;
    }

    public static void main(String[] args) {
        System.out.println("Jugador 1:");
        String apuestaJ1 = pedirApuesta();
        String apuestaJ2 = apuestaJ1.equals("CHO") ? "HAN" : "CHO";
        System.out.println("El jugador 1 elige " + apuestaJ1 + " y el jugador 2 se queda con " + apuestaJ2);

        String resultado = lanzarDosDados();
        System.out.println("Ha salido: " + resultado);

        if (apuestaJ1.equals(resultado)) {
            System.out.println("¡Gana el jugador 1!");
        } else {
            System.out.println("¡Gana el jugador 2!");
        }
    }
}
