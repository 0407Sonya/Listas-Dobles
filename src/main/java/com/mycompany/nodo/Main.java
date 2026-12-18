/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.nodo;

/**
 *
 * @author s8435
 */


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        ejecutarPruebasAutomaticas();
        menuInteractivo();
    }

    private static void ejecutarPruebasAutomaticas() {
        System.out.println("=== BATERÍA DE PRUEBAS: listaDoble ===");
        listaDoble lista = new listaDoble();

        // 1. Casos borde en lista vacía
        System.out.println("eliminarUltimo en vacía: " + lista.eliminarUltimo());
        System.out.println("eliminarPorValor(10) en vacía: " + lista.eliminarPorValor(10));

        // 2. insertarEnPosicion (inicio, final y medio)
        System.out.println("\n--- insertarEnPosicion ---");
        lista.insertarEnPosicion(0, 20);
        lista.insertarEnPosicion(1, 40);
        lista.insertarEnPosicion(1, 30);
        lista.insertarEnPosicion(0, 10);
        lista.imprimirAdelante();
        lista.imprimirAtras();

        // 3. eliminarPorValor (medio e inexistente)
        System.out.println("\n--- eliminarPorValor ---");
        System.out.println("Elimina 30: " + lista.eliminarPorValor(30));
        System.out.println("Elimina 99 (no existe): " + lista.eliminarPorValor(99));
        lista.imprimirAdelante();
        lista.imprimirAtras();

        // 4. eliminarEnPosicion
        System.out.println("\n--- eliminarEnPosicion ---");
        System.out.println("Eliminado en pos 1: " + lista.eliminarEnPosicion(1));
        lista.imprimirAdelante();
        lista.imprimirAtras();

        // 5. eliminarUltimo
        System.out.println("\n--- eliminarUltimo ---");
        System.out.println("eliminarUltimo: " + lista.eliminarUltimo());
        lista.imprimirAdelante();
        lista.imprimirAtras();

        // 6. insertarOrdenado (vacía, inicio, final, medio y duplicado)
        System.out.println("\n--- insertarOrdenado ---");
        listaDoble ordenada = new listaDoble();
        int[] valores = {30, 10, 50, 20, 40, 30, 5, 60};
        for (int v : valores) {
            ordenada.insertarOrdenado(v);
            System.out.print("Insertado " + v + " -> ");
            ordenada.imprimirAdelante();
        }
        System.out.print("Verificación inversa -> ");
        ordenada.imprimirAtras();

        // 7. Validación de índice fuera de rango
        System.out.println("\n--- Validación fuera de rango ---");
        try {
            ordenada.eliminarEnPosicion(99);
        } catch (IndexOutOfBoundsException ex) {
            System.out.println("Excepción controlada correctamente: " + ex.getMessage());
        }
    }

    private static void menuInteractivo() {
        Scanner sc = new Scanner(System.in);
        listaDoble lista = new listaDoble();
        int opcion;

        do {
            System.out.println("\n--- MENÚ LISTA DOBLE ---");
            System.out.println("1. Insertar en posición");
            System.out.println("2. Insertar ordenado");
            System.out.println("3. Eliminar por valor");
            System.out.println("4. Eliminar en posición");
            System.out.println("5. Eliminar último");
            System.out.println("6. Imprimir adelante y atrás");
            System.out.println("0. Salir");
            System.out.print("Opción: ");
            opcion = sc.nextInt();

            try {
                switch (opcion) {
                    case 1 -> {
                        System.out.print("Posición: ");
                        int pos = sc.nextInt();
                        System.out.print("Dato: ");
                        int dato = sc.nextInt();
                        lista.insertarEnPosicion(pos, dato);
                    }
                    case 2 -> {
                        System.out.print("Dato: ");
                        lista.insertarOrdenado(sc.nextInt());
                    }
                    case 3 -> {
                        System.out.print("Valor a eliminar: ");
                        System.out.println("Resultado: " + lista.eliminarPorValor(sc.nextInt()));
                    }
                    case 4 -> {
                        System.out.print("Posición a eliminar: ");
                        System.out.println("Eliminado: " + lista.eliminarEnPosicion(sc.nextInt()));
                    }
                    case 5 -> System.out.println("Eliminado último: " + lista.eliminarUltimo());
                    case 6 -> {
                        lista.imprimirAdelante();
                        lista.imprimirAtras();
                    }
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida.");
                }
            } catch (IndexOutOfBoundsException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        } while (opcion != 0);
    }
}
