import java.util.ArrayList;

public class ArbolBMas {

    private final int orden;
    private NodoArbolBMas raiz;

    public ArbolBMas(int orden) {
        if (orden < 3) {
            throw new IllegalArgumentException("El orden debe ser al menos 3.");
        }
        this.orden = orden;
        raiz = new NodoArbolBMas(true);
    }

    // INSERCIÓN
    public void insertar(int llave) {
        if (buscar(llave)) {
            System.out.println("La llave " + llave + " ya existe.");
            return;
        }

        if (raiz.getLlaves().size() == orden - 1) {
            NodoArbolBMas nuevaRaiz = new NodoArbolBMas(false);
            nuevaRaiz.getHijos().add(raiz);
            dividirHijo(nuevaRaiz, 0);
            raiz = nuevaRaiz;
        }
        insertarNoLleno(raiz, llave);
    }

    private void insertarNoLleno(NodoArbolBMas nodo, int llave) {
        int i = nodo.getLlaves().size() - 1;
        if (nodo.esHoja()) {
            while (i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            nodo.getLlaves().add(i + 1, llave);
        } else {
            while (i >= 0 && llave < nodo.getLlaves().get(i)) {
                i--;
            }
            i++;
            NodoArbolBMas hijo = nodo.getHijos().get(i);
            if (hijo.getLlaves().size() == orden - 1) {
                dividirHijo(nodo, i);
                if (llave > nodo.getLlaves().get(i)) {
                    i++;
                }
            }
            insertarNoLleno(nodo.getHijos().get(i), llave);
        }
    }

    private void dividirHijo(NodoArbolBMas padre, int indice) {
        NodoArbolBMas nodoLleno = padre.getHijos().get(indice);
        NodoArbolBMas nuevoNodo = new NodoArbolBMas(nodoLleno.esHoja());
        int mitad = orden / 2;

        if (nodoLleno.esHoja()) {
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad, nodoLleno.getLlaves().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));

            // Enlazar hojas
            nuevoNodo.setSiguienteHoja(nodoLleno.getSiguienteHoja());
            nodoLleno.setSiguienteHoja(nuevoNodo);

            // La llave separadora es la primera del nuevo nodo
            int llaveMedia = nuevoNodo.getLlaves().get(0);
            padre.getLlaves().add(indice, llaveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        } else {
            int claveMedia = nodoLleno.getLlaves().get(mitad);
            nuevoNodo.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(mitad + 1, nodoLleno.getLlaves().size())));
            nodoLleno.setLlaves(new ArrayList<>(nodoLleno.getLlaves().subList(0, mitad)));

            nuevoNodo.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(mitad + 1, nodoLleno.getHijos().size())));
            nodoLleno.setHijos(new ArrayList<>(nodoLleno.getHijos().subList(0, mitad + 1)));

            padre.getLlaves().add(indice, claveMedia);
            padre.getHijos().add(indice + 1, nuevoNodo);
        }
    }

    // BÚSQUEDA
    public boolean buscar(int llave) {
        return buscarNodo(raiz, llave);
    }

    private boolean buscarNodo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }
        if (i < nodo.getLlaves().size() && llave == nodo.getLlaves().get(i)) {
            return true;
        }
        if (nodo.esHoja()) {
            return false;
        } else {
            return buscarNodo(nodo.getHijos().get(i), llave);
        }
    }

    // elemiminacion simple
    public void eliminar(int llave) {
        eliminarRecursivo(raiz, llave);
    }

    private void eliminarRecursivo(NodoArbolBMas nodo, int llave) {
        int i = 0;
        while (i < nodo.getLlaves().size() && llave > nodo.getLlaves().get(i)) {
            i++;
        }

        if (nodo.esHoja()) {
            if (i < nodo.getLlaves().size() && nodo.getLlaves().get(i) == llave) {
                nodo.getLlaves().remove(i);
            }
        } else {
            eliminarRecursivo(nodo.getHijos().get(i), llave);
        }
    }

    //recorrido pra mostrar rango

    public void mostrarRango(int inicio, int fin) {
        NodoArbolBMas nodo = raiz;

        // Bajar hasta la hoja adecuada
        while (!nodo.esHoja()) {
            int i = 0;
            while (i < nodo.getLlaves().size() && inicio >= nodo.getLlaves().get(i)) {
                i++;
            }
            nodo = nodo.getHijos().get(i);
        }

        // Recorrer las hojas enlazadas
        System.out.print("Llaves en rango [" + inicio + ", " + fin + "]: ");
        while (nodo != null) {
            for (int llave : nodo.getLlaves()) {
                if (llave >= inicio && llave <= fin) {
                    System.out.print(llave + " ");
                } else if (llave > fin) {
                    System.out.println();
                    return;
                }
            }
            nodo = nodo.getSiguienteHoja();
        }
        System.out.println();
    }

    // IMPRESIÓN DEL ÁRBOL

    public void imprimirArbol() {
        imprimirNodo(raiz, "", true);
    }

    private void imprimirNodo(NodoArbolBMas nodo, String indentacion, boolean esUltimo) {
        System.out.println(indentacion + "+- " + (nodo.esHoja() ? "Hoja" : "Interno") + " Nodo: " + nodo.getLlaves());
        indentacion += esUltimo ? "   " : "|  ";
        for (int i = 0; i < nodo.getHijos().size(); i++) {
            imprimirNodo(nodo.getHijos().get(i), indentacion, i == nodo.getHijos().size() - 1);
        }
    }
}
