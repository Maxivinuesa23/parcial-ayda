package org.example;

public class DisenioDeRed{
    public static void main(String[] args) {
        DDRGenerarMatrizRed generarMatrizRed = new DDRGenerarMatrizRed();
        int[][] RedAntenas= new int[11][11];
        RedAntenas= generarMatrizRed.generar();
        
        DDRBuscarCamino buscarCamino = new DDRBuscarCamino();
        buscarCamino.primMST(RedAntenas);
    }
}