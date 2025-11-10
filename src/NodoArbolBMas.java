import java.util.ArrayList;
import java.util.List;

public class NodoArbolBMas {
    private boolean esHoja;
    private List<Integer> llaves;
    private List<NodoArbolBMas> hijos;
    private NodoArbolBMas siguienteHoja; // Enlace entre hojas

    public NodoArbolBMas(boolean esHoja) {
        this.esHoja = esHoja;
        this.llaves = new ArrayList<>();
        this.hijos = new ArrayList<>();
        this.siguienteHoja = null;
    }

    public boolean esHoja() {
        return esHoja;
    }

    public List<Integer> getLlaves() {
        return llaves;
    }

    public void setLlaves(List<Integer> llaves) {
        this.llaves = llaves;
    }

    public List<NodoArbolBMas> getHijos() {
        return hijos;
    }

    public void setHijos(List<NodoArbolBMas> hijos) {
        this.hijos = hijos;
    }

    public NodoArbolBMas getSiguienteHoja() {
        return siguienteHoja;
    }

    public void setSiguienteHoja(NodoArbolBMas siguienteHoja) {
        this.siguienteHoja = siguienteHoja;
    }
}
