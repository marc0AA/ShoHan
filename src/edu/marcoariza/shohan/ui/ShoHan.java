package edu.marcoariza.shohan.ui;

import edu.marcoariza.shohan.ui.Apuestas.Apuestas;

public class ShoHan {
    public static void mostrarInstrucciones() {
        System.out.println("\nINSTRUCCIONES");
        System.out.println("- Juegan dos jugadores y cada uno empieza con 10 fichas.");
        System.out.println("- En cada ronda, el jugador 1 elige CHO (par) o HAN (impar).");
        System.out.println("  El jugador 2 se queda con la otra opción.");
        System.out.println("- Cada jugador apuesta las fichas que quiera, como mínimo una.");
        System.out.println("- Se lanzan dos dados y se suman sus números.");
        System.out.println("- Quien acierta se lleva las fichas apostadas por el otro jugador.");
        System.out.println("- Gana la partida quien se queda con todas las fichas.");
    }

    public static void mostrarMenu() {
        System.out.println("\n=== SHO-HAN ===");
        System.out.println("1. Jugar");
        System.out.println("2. Ver instrucciones");
        System.out.println("3. Salir");
    }

    public static void main(String[] args) {
        int opcion = 0;
        while (opcion != 3) {
            mostrarMenu();
            opcion = Teclado.leerNumero();
            switch (opcion) {
                case 1:
                    Apuestas.jugarPartida();
                    break;
                case 2:
                    mostrarInstrucciones();
                    break;
                case 3:
                    System.out.println("¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Error: opción no válida.");
            }
        }
    }
}
