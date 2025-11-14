package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanResolver {

    private static Map<Character, String> codigosHuffman = new HashMap<>();

    public static void ejecutarCompresion(String parrafo) {
        codigosHuffman = new HashMap<>();
        
        System.out.println("\n-------------------------------------------------");

        Map<Character, Integer> tablaFrecuencias = construirTablaFrecuencias(parrafo);
        System.out.println("a) Tabla de Frecuencias Absolutas:");
        imprimirTablaFrecuencias(tablaFrecuencias);
        System.out.println("-------------------------------------------------");

        System.out.println("b) Construyendo árbol de Huffman...");
        NodoHuffman raiz = construirArbol(tablaFrecuencias);
        System.out.println("   Árbol construido. Raíz tiene frecuencia total: " + raiz.frecuencia);
        System.out.println("-------------------------------------------------");

        System.out.println("c) Matriz de Codificación Binaria (carácter = código):");
        generarCodigos(raiz, "");
        imprimirCodigos(raiz);
        System.out.println("-------------------------------------------------");

        System.out.println("d) Párrafo Codificado (Secuencia de Bits):");
        String codificado = codificarParrafo(parrafo);
        System.out.println(codificado);
        System.out.println("-------------------------------------------------");
        
        //e) comparacion de tamaño
        int bitsOriginales = parrafo.length() * 8;
        int bitsComprimidos = codificado.length();
        System.out.println("e) Comparación de tamaño:");
        System.out.println("   Tamaño Original (ASCII 8-bits): " + bitsOriginales + " bits");
        System.out.println("   Tamaño Comprimido (Huffman):    " + bitsComprimidos + " bits");
        double ahorro = 100.0 - (100.0 * bitsComprimidos / bitsOriginales);
        System.out.printf("   Ahorro: %.2f%%\n", ahorro);
    }

    private static Map<Character, Integer> construirTablaFrecuencias(String texto) {
        Map<Character, Integer> frecuencias = new HashMap<>();
        for (char c : texto.toCharArray()) {
            frecuencias.put(c, frecuencias.getOrDefault(c, 0) + 1);
        }
        return frecuencias;
    }

    private static NodoHuffman construirArbol(Map<Character, Integer> frecuencias) {
        PriorityQueue<NodoHuffman> colaPrioridad = new PriorityQueue<>();

        for (Map.Entry<Character, Integer> entry : frecuencias.entrySet()) {
            colaPrioridad.add(new NodoHuffman(entry.getKey(), entry.getValue(), null, null));
        }

        System.out.println("\n   Proceso de combinacion de nodos:");
        int paso = 1;
        
        while (colaPrioridad.size() > 1) {
            NodoHuffman izquierdo = colaPrioridad.poll();
            NodoHuffman derecho = colaPrioridad.poll();

            int nuevaFrecuencia = izquierdo.frecuencia + derecho.frecuencia;
            NodoHuffman padre = new NodoHuffman('\0', nuevaFrecuencia, izquierdo, derecho);
            
            String izqInfo = izquierdo.esHoja() ? "'" + izquierdo.caracter + "'" : "Nodo(" + izquierdo.frecuencia + ")";
            String derInfo = derecho.esHoja() ? "'" + derecho.caracter + "'" : "Nodo(" + derecho.frecuencia + ")";
            
            System.out.printf("   Paso %d: Combinar %s[%d] + %s[%d] = Nuevo Nodo[%d]\n", 
                paso++, izqInfo, izquierdo.frecuencia, derInfo, derecho.frecuencia, nuevaFrecuencia);
            
            colaPrioridad.add(padre);
        }
        
        NodoHuffman raiz = colaPrioridad.poll();
        System.out.println("\n   Arbol binario de codificacion:");
        imprimirArbol(raiz, "", true);
        System.out.println();
        
        return raiz;
    }

    private static void generarCodigos(NodoHuffman nodo, String codigoActual) {
        if (nodo == null) {
            return;
        }

        if (nodo.esHoja()) {
            if (codigoActual.isEmpty()) {
                codigoActual = "0";
            }
            codigosHuffman.put(nodo.caracter, codigoActual);
            return;
        }

        generarCodigos(nodo.izquierdo, codigoActual + "0");
        generarCodigos(nodo.derecho, codigoActual + "1");
    }

    private static String codificarParrafo(String parrafo) {
        StringBuilder sb = new StringBuilder();
        for (char c : parrafo.toCharArray()) {
            sb.append(codigosHuffman.get(c));
        }
        return sb.toString();
    }

    private static void imprimirTablaFrecuencias(Map<Character, Integer> tablaFrecuencias) {
        for (Map.Entry<Character, Integer> entry : tablaFrecuencias.entrySet()) {
            String caracter = (entry.getKey() == ' ') ? "' '" : String.valueOf(entry.getKey());
            System.out.printf("   Carácter: %-5s | Frecuencia: %d\n", caracter, entry.getValue());
        }
    }

    private static void imprimirCodigos(NodoHuffman nodo) {
        if (nodo.esHoja()) {
            String caracter = (nodo.caracter == ' ') ? "' '" : String.valueOf(nodo.caracter);
            System.out.printf("   %-10s | Freq: %-2d | Código: %s\n", 
                "'" + caracter + "'", nodo.frecuencia, codigosHuffman.get(nodo.caracter));
            return;
        }
        if (nodo.izquierdo != null) {
            imprimirCodigos(nodo.izquierdo);
        }
        if (nodo.derecho != null) {
            imprimirCodigos(nodo.derecho);
        }
    }

    private static void imprimirArbol(NodoHuffman nodo, String prefijo, boolean esUltimo) {
        if (nodo == null) return;
        
        System.out.print(prefijo);
        System.out.print(esUltimo ? "└── " : "├── ");
        
        if (nodo.esHoja()) {
            String car = (nodo.caracter == ' ') ? "ESPACIO" : String.valueOf(nodo.caracter);
            System.out.println("[" + car + "] (" + nodo.frecuencia + ")");
        } else {
            System.out.println("Nodo (" + nodo.frecuencia + ")");
        }
        
        if (!nodo.esHoja()) {
            String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
            if (nodo.izquierdo != null) {
                imprimirArbol(nodo.izquierdo, nuevoPrefijo, nodo.derecho == null);
            }
            if (nodo.derecho != null) {
                imprimirArbol(nodo.derecho, nuevoPrefijo, true);
            }
        }
    }
}