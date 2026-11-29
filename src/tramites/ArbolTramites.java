package tramites;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Árbol Binario de Búsqueda de trámites, ordenado por folio.
 *
 * La regla es la de siempre: los folios menores van a la izquierda y los
 * mayores a la derecha. Por eso el recorrido inorden sale ordenado, que es
 * justo lo que necesita la oficina para listar los trámites.
 */
public class ArbolTramites {

    private NodoArbol raiz;
    private int totalNodos;

    public boolean estaVacio() {
        return raiz == null;
    }

    public int getTotalNodos() {
        return totalNodos;
    }

    /**
     * Inserta un trámite. Devuelve false si el folio ya existe, porque el
     * caso pide folios únicos y no tiene sentido duplicarlos.
     */
    public boolean insertar(Tramite tramite) {
        Objects.requireNonNull(tramite, "El trámite no puede ser nulo.");

        if (raiz == null) {
            raiz = new NodoArbol(tramite);
            totalNodos++;
            return true;
        }
        return insertarDesde(raiz, tramite);
    }

    private boolean insertarDesde(NodoArbol actual, Tramite nuevo) {
        int comparacion = Integer.compare(nuevo.getFolio(), actual.getTramite().getFolio());

        if (comparacion == 0) {
            return false;
        }

        if (comparacion < 0) {
            if (actual.getIzquierdo() == null) {
                actual.setIzquierdo(new NodoArbol(nuevo));
                totalNodos++;
                return true;
            }
            return insertarDesde(actual.getIzquierdo(), nuevo);
        }

        if (actual.getDerecho() == null) {
            actual.setDerecho(new NodoArbol(nuevo));
            totalNodos++;
            return true;
        }
        return insertarDesde(actual.getDerecho(), nuevo);
    }

    /**
     * Busca por folio. En cada comparación se descarta una rama completa,
     * así que no hace falta revisar todo el árbol.
     *
     * @return el trámite, o null si no existe
     */
    public Tramite buscar(int folio) {
        return buscarDesde(raiz, folio);
    }

    private Tramite buscarDesde(NodoArbol actual, int folio) {
        if (actual == null) {
            return null;
        }

        int comparacion = Integer.compare(folio, actual.getTramite().getFolio());
        if (comparacion == 0) {
            return actual.getTramite();
        }
        if (comparacion < 0) {
            return buscarDesde(actual.getIzquierdo(), folio);
        }
        return buscarDesde(actual.getDerecho(), folio);
    }

    public boolean contiene(int folio) {
        return buscar(folio) != null;
    }

    /** Inorden: izquierda, raíz, derecha. Sale ordenado por folio. */
    public List<Tramite> recorridoInorden() {
        List<Tramite> resultado = new ArrayList<>();
        inorden(raiz, resultado);
        return resultado;
    }

    private void inorden(NodoArbol nodo, List<Tramite> resultado) {
        if (nodo == null) {
            return;
        }
        inorden(nodo.getIzquierdo(), resultado);
        resultado.add(nodo.getTramite());
        inorden(nodo.getDerecho(), resultado);
    }

    /** Preorden: raíz, izquierda, derecha. Sirve para ver cómo se armó el árbol. */
    public List<Tramite> recorridoPreorden() {
        List<Tramite> resultado = new ArrayList<>();
        preorden(raiz, resultado);
        return resultado;
    }

    private void preorden(NodoArbol nodo, List<Tramite> resultado) {
        if (nodo == null) {
            return;
        }
        resultado.add(nodo.getTramite());
        preorden(nodo.getIzquierdo(), resultado);
        preorden(nodo.getDerecho(), resultado);
    }

    /** Postorden: izquierda, derecha, raíz. */
    public List<Tramite> recorridoPostorden() {
        List<Tramite> resultado = new ArrayList<>();
        postorden(raiz, resultado);
        return resultado;
    }

    private void postorden(NodoArbol nodo, List<Tramite> resultado) {
        if (nodo == null) {
            return;
        }
        postorden(nodo.getIzquierdo(), resultado);
        postorden(nodo.getDerecho(), resultado);
        resultado.add(nodo.getTramite());
    }

    /**
     * Recorre el árbol en inorden y guarda sólo los trámites del tipo pedido.
     * Al usar inorden, la lista filtrada también queda ordenada por folio.
     */
    public List<Tramite> listarPorTipo(TipoTramite tipo) {
        Objects.requireNonNull(tipo, "El tipo no puede ser nulo.");
        List<Tramite> resultado = new ArrayList<>();
        filtrarPorTipo(raiz, tipo, resultado);
        return resultado;
    }

    private void filtrarPorTipo(NodoArbol nodo, TipoTramite tipo, List<Tramite> resultado) {
        if (nodo == null) {
            return;
        }
        filtrarPorTipo(nodo.getIzquierdo(), tipo, resultado);
        if (nodo.getTramite().getTipo() == tipo) {
            resultado.add(nodo.getTramite());
        }
        filtrarPorTipo(nodo.getDerecho(), tipo, resultado);
    }

    /** Altura en niveles: vacío = 0, sólo raíz = 1. */
    public int altura() {
        return alturaDe(raiz);
    }

    private int alturaDe(NodoArbol nodo) {
        if (nodo == null) {
            return 0;
        }
        int izquierda = alturaDe(nodo.getIzquierdo());
        int derecha = alturaDe(nodo.getDerecho());
        return 1 + Math.max(izquierda, derecha);
    }
}
