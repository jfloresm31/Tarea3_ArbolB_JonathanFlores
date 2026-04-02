public class NodoArbolB {
    int[] llaves;
    int t; // Grado mínimo
    NodoArbolB[] hijos;
    int n; // Número actual de llaves
    boolean esHoja;

    public NodoArbolB(int t, boolean esHoja) {
        this.t = t;
        this.esHoja = esHoja;
        this.llaves = new int[2 * t - 1];
        this.hijos = new NodoArbolB[2 * t];
        this.n = 0;
    }

    public NodoArbolB buscar(int k) {
        int i = 0;
        while (i < n && k > llaves[i]) {
            i++;
        }
        if (i < n && llaves[i] == k) {
            return this;
        }
        if (esHoja) {
            return null;
        }
        return hijos[i].buscar(k);
    }
}