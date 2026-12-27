package edu.marcoariza.shohan.ui.Apuestas;

import edu.marcoariza.shohan.ui.Dado.Dado;

import java.util.Scanner;

public class Apuestas {
    // función que pregunta cuántas fichas se apuestan, hasta que la cantidad es correcta
    public static int pedirApuesta(int fichas) {
        int apuesta = 0;
        while (apuesta < 1 || apuesta > fichas) {
            System.out.println("Tienes " + fichas + " fichas. ¿Cuántas apuestas?");
            apuesta = new Scanner(System.in).nextInt();
            if (apuesta < 1 || apuesta > fichas) {
                System.out.println("Error: cantidad incorrecta");
            }
        }
        return apuesta;
    }

    // procedimiento que juega rondas hasta que un jugador se queda sin fichas
    public static void jugarPartida() {
        int fichas_jugador1 = 10;
        int fichas_jugador2 = 10;

        while (fichas_jugador1 > 0 && fichas_jugador2 > 0) {
            System.out.println("Jugador 1:");
            String eleccion = Dado.pedirApuesta();
            int apuesta1 = pedirApuesta(fichas_jugador1);

            System.out.println("Jugador 2 (te quedas con la otra opción):");
            int apuesta2 = pedirApuesta(fichas_jugador2);

            String resultado = Dado.lanzarDosDados();
            System.out.println("Ha salido: " + resultado);

            if (eleccion.equals(resultado)) {
                System.out.println("Gana la ronda el Jugador 1");
                fichas_jugador1 = fichas_jugador1 + apuesta2;
                fichas_jugador2 = fichas_jugador2 - apuesta2;
            } else {
                System.out.println("Gana la ronda el Jugador 2");
                fichas_jugador1 = fichas_jugador1 - apuesta1;
                fichas_jugador2 = fichas_jugador2 + apuesta1;
            }
            System.out.println("J1: " + fichas_jugador1 + " fichas, J2: " + fichas_jugador2 + " fichas");
        }

        if (fichas_jugador1 > 0) {
            System.out.println("Gana el Jugador 1");
        } else {
            System.out.println("Gana el Jugador 2");
        }
    }
}
