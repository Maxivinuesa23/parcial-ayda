package org.example;

public class Backtracking {
    private static final int N = 9;

    public static boolean resolverSudoku(int[][] tablero){
        for (int fila = 0; fila <N; fila++){
            for (int col = 0; col < N; col++){

                if (tablero[fila][col] == 0) {
                    //probar numeros del 1 al 9
                    for (int num = 1; num <= 9; num++) {
                        if (esValido(tablero, fila, col, num)) {
                            tablero[fila][col] = num;

                            if (resolverSudoku(tablero)) {
                                return true;
                            }

                            //backtrack
                            tablero[fila][col] = 0;
                        }
                    }
                    return false;
                }
            }
        }

        return true;
    }

    private static boolean esValido(int[][] tablero, int fila, int col, int num) {
        //comprobar fila
        for (int i = 0; i < N; i++) {
            if (tablero[fila][i] == num) {
                return false;
            }
        }

        //comprobar columna
        for (int i = 0; i < N; i++) {
            if (tablero[i][col] == num) {
                return false;
            }
        }

        //comprobar subcuadricula 3x3
        int filaInicio = (fila / 3) * 3;
        int colInicio = (col / 3) * 3;

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (tablero[filaInicio + i][colInicio + j] == num) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * Funcion de utilidad para imprimir el tablero.
     */
    public static void imprimirTablero(int[][] tablero) {
        for (int i = 0; i < N; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("---------------------");
            }
            for (int j = 0; j < N; j++) {
                if (j % 3 == 0 && j != 0) {
                    System.out.print("| ");
                }
                System.out.print(tablero[i][j] + " ");
            }
            System.out.println();
        }
    }
}
