package edu.marcoariza.shohan.ui.Apuestas;

import edu.marcoariza.shohan.ui.Dado.Dado;
import edu.marcoariza.shohan.ui.Teclado;

public class Apuestas {
    public static int pedirApuesta(int fichas) {
        System.out.println("Tienes " + fichas + " fichas. ¿Cuántas apuestas?");
        int apuesta = Teclado.leerNumero();
        while (apuesta < 1 || apuesta > fichas) {
            System.out.println("Error: debes apostar entre 1 y " + fichas + " fichas.");
            apuesta = Teclado.leerNumero();
        }
        return apuesta;
    }

    // Juega rondas hasta que un jugador se queda con todas las fichas.
    public static void jugarPartida() {
        int fichas_jugador1 = 10;
        int fichas_jugador2 = 10;

        while (fichas_jugador1 > 0 && fichas_jugador2 > 0) {
            System.out.println("\nJugador 1");
            String eleccionJ1 = Dado.pedirApuesta();
            String eleccionJ2 = eleccionJ1.equals("CHO") ? "HAN" : "CHO";
            int apuestaJ1 = pedirApuesta(fichas_jugador1);

            System.out.println("\nJugador 2 (juega con " + eleccionJ2 + ")");
            int apuestaJ2 = pedirApuesta(fichas_jugador2);

            String resultado = Dado.lanzarDosDados();
            System.out.println("Ha salido: " + resultado);

            // El ganador se lleva las fichas que ha apostado el otro jugador
            if (eleccionJ1.equals(resultado)) {
                System.out.println("Gana la ronda el Jugador 1");
                fichas_jugador1 = fichas_jugador1 + apuestaJ2;
                fichas_jugador2 = fichas_jugador2 - apuestaJ2;
            } else {
                System.out.println("Gana la ronda el Jugador 2");
                fichas_jugador1 = fichas_jugador1 - apuestaJ1;
                fichas_jugador2 = fichas_jugador2 + apuestaJ1;
            }
            System.out.println("J1: " + fichas_jugador1 + " fichas, J2: " + fichas_jugador2 + " fichas");
        }

        if (fichas_jugador1 > 0) {
            System.out.println("\n¡El Jugador 1 gana la partida!");
        } else {
            System.out.println("\n¡El Jugador 2 gana la partida!");
        }
    }
}
