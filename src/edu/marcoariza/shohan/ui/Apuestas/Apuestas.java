package edu.marcoariza.shohan.ui.Apuestas;

import java.util.Scanner;

public class Apuestas {
    public static int pedirApuesta(int fichas) {
        int apuesta = 0;
        while (apuesta < 1 || apuesta > fichas) {
            System.out.println("Tienes " + fichas + " fichas. ¿Cuántas apuestas?");
            apuesta = new Scanner(System.in).nextInt();
        }
        return apuesta;
    }
    public static int jugarTurno(int jugador, int fichas, int suma) {
        System.out.println("\nJugador " + jugador);
        int apuesta = pedirApuesta(fichas);

        System.out.println("¿Par o impar?");
        String eleccion = new Scanner(System.in).next();

        String resultado;
        if (suma % 2 == 0) {
            resultado = "par";
        } else {
            resultado = "impar";
        }

        if (eleccion.equalsIgnoreCase(resultado)) {
            fichas = fichas + apuesta;
        } else {
            fichas = fichas - apuesta;
        }

        return fichas;
    }
    public static void main(String[] args) {
        int fichas_jugador1 = 10;
        int fichas_jugador2 = 10;

        while (fichas_jugador1 > 0 && fichas_jugador2 > 0) {
            int suma = (int) (Math.random() * 6) + (int) (Math.random() * 6) + 2;

            fichas_jugador1 = jugarTurno(1, fichas_jugador1, suma);
            fichas_jugador2 = jugarTurno(2, fichas_jugador2, suma);

            System.out.println("Ha salido " + suma + ". J1: " + fichas_jugador1 + " fichas, J2: " + fichas_jugador2);
        }

        if (fichas_jugador1 > 0) {
            System.out.println("Gana el Jugador 1");
        } else if (fichas_jugador2 > 0) {
            System.out.println("Gana el Jugador 2");
        } else {
            System.out.println("Empate");
        }
    }
}
