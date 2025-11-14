package org.example;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class DDRBuscarCamino {

    // Clase interna para almacenar una arista (padre, hijo, peso) en el orden de selección
    private static class Arista {
        int padre;
        int hijo;
        int peso;

        public Arista(int p, int h, int pe) {
            this.padre = p;
            this.hijo = h;
            this.peso = pe;
        }
    }

    // Mapea índice numérico (0=A, 1=B, ..., 10=K) a carácter
    private char mapToChar(int index) {
        // 'A' es el valor ASCII para el índice 0
        return (char) ('A' + index);
    }

    /**
     * Función auxiliar para encontrar el índice del nodo con el valor 'key' más pequeño
     * que aún no se ha incluido en el MST.
     */
    private int findMinKey(int[] key, boolean[] inMST) {
        int min = Integer.MAX_VALUE;
        int min_index = -1;
        
        for (int v = 0; v < key.length; v++) {
            if (inMST[v] == false && key[v] < min) {
                min = key[v];
                min_index = v;
            }
        }
        
        // El nodo con el 'key' mínimo que no está en el MST es el que se selecciona.
        return min_index;
    }

    /**
     * Implementa el algoritmo de Prim para encontrar el Árbol de Expansión Mínima (MST),
     * comenzando la construcción desde el nodo de índice 1 (B) e imprimiendo el resultado
     * en el orden de selección.
     *
     * @param RedAntenas La matriz de adyacencia ponderada de la red.
     * @return El peso total del MST.
     */
    public int primMST(int[][] RedAntenas) {
        int V = RedAntenas.length; // Número de vértices (Antenas)
        final int START_NODE = 1; // El nodo de inicio es 1 (B)

        // Lista para almacenar las aristas EN EL ORDEN EN QUE SON SELECCIONADAS
        List<Arista> mstEdges = new ArrayList<>();
        
        // 1. Inicialización de estructuras
        int[] key = new int[V];
        Arrays.fill(key, Integer.MAX_VALUE);
        
        int[] parent = new int[V];
        Arrays.fill(parent, -1);
        
        boolean[] inMST = new boolean[V];
        Arrays.fill(inMST, false);
        
        // Establecemos el nodo de inicio (1) con clave 0
        key[START_NODE] = 0; 
        
        // 2. Iteración para construir el MST
        // El bucle corre V veces (11), una vez para seleccionar a cada nodo.
        for (int count = 0; count < V; count++) {
            
            // Encuentra el nodo 'u' con la clave mínima para agregarlo al MST.
            int u = findMinKey(key, inMST);
            
            if (u == -1) break; 
            
            inMST[u] = true;
            
            // Si no es el nodo de inicio, la arista (parent[u], u) es la que se acaba de seleccionar.
            if (u != START_NODE) {
                // Se registra la arista en el momento exacto de su selección.
                mstEdges.add(new Arista(parent[u], u, key[u]));
            }
            
            // Actualizar las claves y padres de los nodos adyacentes a 'u'.
            for (int v = 0; v < V; v++) {
                // Si existe arista (RedAntenas[u][v] > 0), no está en el MST, y es más barata que la clave actual de 'v'.
                if (RedAntenas[u][v] > 0 && inMST[v] == false && RedAntenas[u][v] < key[v]) {
                    parent[v] = u;
                    key[v] = RedAntenas[u][v];
                }
            }
        }
        
        // 3. Imprimir el paso a paso del algoritmo de Prim
        
        System.out.println("\n========== PASO A PASO DEL ALGORITMO DE PRIM ==========\n");
        System.out.println("Inicio: Nodo " + mapToChar(START_NODE) + "\n");
        
        int totalWeight = 0;
        int order = 1;

        for (Arista edge : mstEdges) {
            char padreChar = mapToChar(edge.padre);
            char hijoChar = mapToChar(edge.hijo);
            
            System.out.println("Paso " + order + ":");
            System.out.println("  ├─ Arista seleccionada: " + padreChar + " → " + hijoChar);
            System.out.println("  ├─ Peso: " + edge.peso);
            System.out.println("  └─ Peso acumulado: " + (totalWeight + edge.peso));
            System.out.println();
            
            order++;
            totalWeight += edge.peso;
        }
        
        System.out.println("=======================================================\n");
        
        // 4. Listar las aristas finales del MST
        System.out.println("╔════════════════════════════════════════════════════╗");
        System.out.println("║     ARISTAS FINALES DE LA RED RESULTANTE (MST)     ║");
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.println("║  Nº  │  Desde  │  Hasta  │  Peso                 ║");
        System.out.println("╠═════─┼─────────┼─────────┼───────────────────────╣");
        
        int num = 1;
        for (Arista edge : mstEdges) {
            char padreChar = mapToChar(edge.padre);
            char hijoChar = mapToChar(edge.hijo);
            System.out.printf("║  %2d  │    %c    │    %c    │   %3d                ║\n", 
                            num++, padreChar, hijoChar, edge.peso);
        }
        
        System.out.println("╠════════════════════════════════════════════════════╣");
        System.out.printf("║  PESO TOTAL DE LA RED: %-27d ║\n", totalWeight);
        System.out.println("╚════════════════════════════════════════════════════╝\n");
        
        // Imprimir grafo del MST
        System.out.println("\nRepresentación Gráfica del MST:\n");
        imprimirGrafoMST(mstEdges, V);
        
        return totalWeight;
    }
    
    private void imprimirGrafoMST(List<Arista> mstEdges, int V) {
        // Crear lista de adyacencia del MST
        List<List<Integer>> adj = new ArrayList<>();
        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }
        
        // Llenar la lista de adyacencia con las aristas del MST
        for (Arista edge : mstEdges) {
            adj.get(edge.padre).add(edge.hijo);
            adj.get(edge.hijo).add(edge.padre);
        }
        
        // Encontrar el nodo raíz (el que tiene más conexiones o el nodo B=1)
        int raiz = 1; // Nodo B
        
        // Array para marcar nodos visitados
        boolean[] visitado = new boolean[V];
        
        // Imprimir el árbol usando DFS
        imprimirNodoRecursivo(raiz, -1, adj, visitado, "", true);
    }
    
    private void imprimirNodoRecursivo(int nodo, int padre, List<List<Integer>> adj, 
                                       boolean[] visitado, String prefijo, boolean esUltimo) {
        visitado[nodo] = true;
        
        // Imprimir el nodo actual
        System.out.print(prefijo);
        System.out.print(esUltimo ? "└── " : "├── ");
        System.out.println("[" + mapToChar(nodo) + "]");
        
        // Obtener hijos (excluyendo el padre)
        List<Integer> hijos = new ArrayList<>();
        for (int vecino : adj.get(nodo)) {
            if (vecino != padre && !visitado[vecino]) {
                hijos.add(vecino);
            }
        }
        
        // Imprimir cada hijo
        for (int i = 0; i < hijos.size(); i++) {
            int hijo = hijos.get(i);
            boolean esUltimoHijo = (i == hijos.size() - 1);
            String nuevoPrefijo = prefijo + (esUltimo ? "    " : "│   ");
            imprimirNodoRecursivo(hijo, nodo, adj, visitado, nuevoPrefijo, esUltimoHijo);
        }
    }
}