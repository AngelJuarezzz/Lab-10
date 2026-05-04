public class Main {
    public static void main(String[] args) {
        Trie t = new Trie();

        t.insert("casa");
        t.insert("casa");
        t.insert("carro");
        t.insert("carne");
        t.insert("camino");
        t.insert("carro");

        System.out.println(t.search("carro"));
        System.out.println(t.search("carta"));
        System.out.println(t.startsWith("car"));

        System.out.println(t.autocomplete("ca", 2));
        System.out.println(t.autocomplete("car", 2));
        System.out.println(t.autocomplete("c", 3));
        System.out.println(t.autocomplete("c", 5));

        t.bfs();
    }
}