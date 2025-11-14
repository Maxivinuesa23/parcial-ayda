package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scc = new Scanner(System.in);
        int opc;

        do{
            System.out.println("[1] RESOLVER SUDOKU CON BACKTRACKING");
            System.out.println("[2] COMPRIMIR DATOS DE FORMA EFICIENTE");
            System.out.println("[3] DISEÑO RED DE ANTENAS");
            System.out.println("[0] SALIR");
            opc = scc.nextInt();
            scc.nextLine();

            switch(opc){

            case 1:
                long inicioSudoku = System.nanoTime();
                
                int[][] tablero = {
                    {0, 0, 4, 0, 0, 0, 7, 0, 0},
                    {0, 8, 5, 0, 1, 0, 2, 9, 0},
                    {1, 0, 0, 3, 0, 4, 0, 0, 8},
                    {0, 0, 1, 0, 6, 8, 9, 0, 0},
                    {0, 5, 0, 9, 0, 1, 0, 8, 0},
                    {0, 0, 9, 2, 3, 0, 1, 0, 0},
                    {5, 0, 0, 1, 0, 9, 0, 0, 7},
                    {0, 9, 6, 0, 8, 0, 3, 2, 0},
                    {0, 0, 8, 0, 0, 0, 5, 0, 0}
                };

                System.out.println("Tablero Original:");
                Backtracking.imprimirTablero(tablero);
                System.out.println("\nResolviendo...");

                if (Backtracking.resolverSudoku(tablero)) {
                    System.out.println("¡Sudoku Resuelto!");
                    Backtracking.imprimirTablero(tablero);
                } else {
                    System.out.println("Este Sudoku no tiene solución.");
                }

            long finSudoku = System.nanoTime();
            long duracionSudoku = finSudoku - inicioSudoku;

            System.out.println("\nTiempo de ejecución: " + duracionSudoku / 1_000_000 + " ms");

            System.out.println("\nPRESIONA ENTER PARA CONTINUAR...");
            scc.nextLine();
                break;

            case 2:
                long inicioCompresion = System.nanoTime();
                
                String parrafo = "Esto reduce la cantidad de bits necesarios para representar la información, sin pérdida de datos.";
                
                System.out.println("--- Compresión de Datos (Huffman) ---");
                System.out.println("Párrafo original: " + parrafo);
                
                HuffmanResolver.ejecutarCompresion(parrafo);
                
                long finCompresion = System.nanoTime();
                long duracionCompresion = finCompresion - inicioCompresion;
                
                System.out.println("\nTiempo de ejecución: " + duracionCompresion / 1_000_000 + " ms");
                System.out.println("\nPRESIONA ENTER PARA CONTINUAR...");
                scc.nextLine();
                break;

            case 3:
                long inicioAntenas = System.nanoTime();
                
                DDRGenerarMatrizRed generarMatrizRed = new DDRGenerarMatrizRed();
                int[][] RedAntenas = new int[11][11];
                RedAntenas = generarMatrizRed.generar();
                
                DDRBuscarCamino buscarCamino = new DDRBuscarCamino();
                buscarCamino.primMST(RedAntenas);
                
                long finAntenas = System.nanoTime();
                long duracionAntenas = finAntenas - inicioAntenas;
                
                System.out.println("\nTiempo de ejecución: " + duracionAntenas / 1_000_000 + " ms");

                System.out.println("[B] Nosotros elegimos el metodo PRIM que se asocia al metodo voraz el cual en cada punto o paso decide la mejor eleccion a tomar.");
                System.out.println("\nPRESIONA ENTER PARA CONTINUAR...");
                scc.nextLine();
                break;

            case 0:
                System.out.println("SALIENDO DEL PROGRAMA....");
                break;

            default:
                System.out.println("OPCION NO VALIDA. SELECCIONE UNA OPCION VALIDA.");
                System.out.println("\nPRESIONA ENTER PARA CONTINUAR...");
                scc.nextLine();
                break;
            }
        }while (opc != 0);
        
        scc.close();
    }
}