package edu.marcoariza.shohan.ui;

import edu.marcoariza.shohan.ui.Apuestas.Apuestas;

import java.util.Scanner;

public class ShoHan {
    public static void mostrarMenu() {
        System.out.println("""
                SHO-HAN
                1. Jugar
                2. Ver instrucciones
                3. Salir
                """);
    }

    public static void mostrarInstrucciones() {
        System.out.println("""
                Cada jugador empieza con 10 fichas.
                El jugador 1 elige CHO (par) o HAN (impar) y el jugador 2 se queda con la otra opción.
                Cada jugador apuesta sus fichas y se lanzan dos dados.
                Si la suma es par sale CHO y si es impar sale HAN.
                El que acierta se lleva las fichas que ha apostado el otro.
                Gana el que se queda con todas las fichas.
                """);
    }

    public static void main(String[] args) {
        int opcion = 0;
        while (opcion != 3) {
            mostrarMenu();
            opcion = new Scanner(System.in).nextInt();
            switch (opcion) {
                case 1:
                    Apuestas.jugarPartida();
                    break;
                case 2:
                    mostrarInstrucciones();
                    break;
                case 3:
                    System.out.println("Programa finalizado");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        }
    }
}
