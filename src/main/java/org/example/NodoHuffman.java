package org.example;

public class NodoHuffman implements Comparable<NodoHuffman>{
    char caracter;
    int frecuencia;

    NodoHuffman izquierdo, derecho;

    public NodoHuffman(char caracter, int frecuencia, NodoHuffman izquierdo, NodoHuffman derecho) {
        this.caracter = caracter;
        this.frecuencia = frecuencia;
        this.izquierdo = izquierdo;
        this.derecho = derecho;
    }

    boolean esHoja() {
        return this.izquierdo == null && this.derecho == null;
    }

    @Override
    public int compareTo(NodoHuffman otro) {
        return this.frecuencia - otro.frecuencia;
    }
}