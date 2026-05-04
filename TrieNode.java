import java.util.*;

class TrieNode {
    Map<Character, TrieNode> hijos = new HashMap<>();
    boolean esFinDePalabra = false;
    int frecuencia = 0;
    long tiempoInsercion;

    public TrieNode() {
        this.tiempoInsercion = System.nanoTime();
    }
}