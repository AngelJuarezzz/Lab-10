import java.util.*;

public class Trie {
    private final TrieNode raiz;

    public Trie() {
        raiz = new TrieNode();
    }

    public void insert(String word) {
        TrieNode actual = raiz;
        for (char c : word.toCharArray()) {
            actual.hijos.putIfAbsent(c, new TrieNode());
            actual = actual.hijos.get(c);
        }
        actual.esFinDePalabra = true;
        actual.frecuencia++;
    }

    public boolean search(String word) {
        TrieNode nodo = buscarNodo(word);
        return nodo != null && nodo.esFinDePalabra;
    }

    public boolean startsWith(String prefix) {
        return buscarNodo(prefix) != null;
    }

    private TrieNode buscarNodo(String str) {
        TrieNode actual = raiz;
        for (char c : str.toCharArray()) {
            actual = actual.hijos.get(c);
            if (actual == null) return null;
        }
        return actual;
    }

    public void preorder() {
        recorrerPreorder(raiz, "");
    }

    private void recorrerPreorder(TrieNode nodo, String palabra) {
        if (nodo.esFinDePalabra) System.out.println(palabra);
        for (var entry : nodo.hijos.entrySet()) {
            recorrerPreorder(entry.getValue(), palabra + entry.getKey());
        }
    }

    public void postorder() {
        recorrerPostorder(raiz);
        System.out.println();
    }

    private void recorrerPostorder(TrieNode nodo) {
        for (TrieNode hijo : nodo.hijos.values()) {
            recorrerPostorder(hijo);
        }
        if (nodo != raiz) System.out.print("node ");
    }

    public void bfs() {
        Queue<TrieNode> fila = new LinkedList<>();
        fila.add(raiz);
        while (!fila.isEmpty()) {
            TrieNode temp = fila.poll();
            for (var entry : temp.hijos.entrySet()) {
                System.out.print(entry.getKey() + " ");
                fila.add(entry.getValue());
            }
        }
        System.out.println();
    }

    public List<String> autocomplete(String prefix) {
        return autocomplete(prefix, Integer.MAX_VALUE);
    }

    public List<String> autocomplete(String prefix, int k) {
        TrieNode nodoPrefijo = buscarNodo(prefix);
        if (nodoPrefijo == null) return new ArrayList<>();

        List<PalabraInfo> lista = new ArrayList<>();
        recolectar(nodoPrefijo, prefix, lista);

        lista.sort((a, b) -> {
            if (b.frecuencia != a.frecuencia) return b.frecuencia - a.frecuencia;
            return Long.compare(a.tiempoInsercion, b.tiempoInsercion);
        });

        List<String> resultado = new ArrayList<>();
        for (int i = 0; i < Math.min(k, lista.size()); i++) {
            resultado.add(lista.get(i).palabra);
        }
        return resultado;
    }

    private void recolectar(TrieNode nodo, String actual, List<PalabraInfo> lista) {
        if (nodo.esFinDePalabra) {
            lista.add(new PalabraInfo(actual, nodo.frecuencia, nodo.tiempoInsercion));
        }
        for (var entry : nodo.hijos.entrySet()) {
            recolectar(entry.getValue(), actual + entry.getKey(), lista);
        }
    }

    private static class PalabraInfo {
        String palabra;
        int frecuencia;
        long tiempoInsercion;

        PalabraInfo(String p, int f, long t) {
            this.palabra = p;
            this.frecuencia = f;
            this.tiempoInsercion = t;
        }
    }
}