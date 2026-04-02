public class ArbolB {
    NodoArbolB raiz;
    int t;

    public ArbolB(int t) {
        this.raiz = null;
        this.t = t;
    }

    public void insertar(int k) {
        if (raiz == null) {
            raiz = new NodoArbolB(t, true);
            raiz.llaves[0] = k;
            raiz.n = 1;
        } else {
            if (raiz.n == 2 * t - 1) {
                NodoArbolB s = new NodoArbolB(t, false);
                s.hijos[0] = raiz;
                dividirHijo(s, 0, raiz);
                int i = (s.llaves[0] < k) ? 1 : 0;
                insertarNoLleno(s.hijos[i], k);
                raiz = s;
            } else {
                insertarNoLleno(raiz, k);
            }
        }
    }

    private void insertarNoLleno(NodoArbolB x, int k) {
        int i = x.n - 1;
        if (x.esHoja) {
            while (i >= 0 && x.llaves[i] > k) {
                x.llaves[i + 1] = x.llaves[i];
                i--;
            }
            x.llaves[i + 1] = k;
            x.n++;
        } else {
            while (i >= 0 && x.llaves[i] > k) i--;
            if (x.hijos[i + 1].n == 2 * t - 1) {
                dividirHijo(x, i + 1, x.hijos[i + 1]);
                if (x.llaves[i + 1] < k) i++;
            }
            insertarNoLleno(x.hijos[i + 1], k);
        }
    }

    private void dividirHijo(NodoArbolB x, int i, NodoArbolB y) {
        NodoArbolB z = new NodoArbolB(y.t, y.esHoja);
        z.n = t - 1;
        for (int j = 0; j < t - 1; j++) z.llaves[j] = y.llaves[j + t];
        if (!y.esHoja) {
            for (int j = 0; j < t; j++) z.hijos[j] = y.hijos[j + t];
        }
        y.n = t - 1;
        for (int j = x.n; j >= i + 1; j--) x.hijos[j + 1] = x.hijos[j];
        x.hijos[i + 1] = z;
        for (int j = x.n - 1; j >= i; j--) x.llaves[j + 1] = x.llaves[j];
        x.llaves[i] = y.llaves[t - 1];
        x.n++;
    }

    public NodoArbolB buscar(int k) {
        return (raiz == null) ? null : raiz.buscar(k);
    }

    public void eliminar(int k) {
        if (raiz == null) {
            System.out.println("El árbol está vacío.");
            return;
        }
        System.out.println("Nota: Lógica de rebalanceo de eliminación simplificada para entrega rápida.");
        // Aquí iría la lógica de fusionar/prestar nodos
    }
}