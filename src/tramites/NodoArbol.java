package tramites;

/**
 * Nodo del árbol. Guarda un trámite y los enlaces a sus dos hijos.
 * Es de uso interno del paquete; desde afuera se trabaja con ArbolTramites.
 */
final class NodoArbol {

    private final Tramite tramite;
    private NodoArbol izquierdo;
    private NodoArbol derecho;

    NodoArbol(Tramite tramite) {
        this.tramite = tramite;
    }

    Tramite getTramite() {
        return tramite;
    }

    NodoArbol getIzquierdo() {
        return izquierdo;
    }

    void setIzquierdo(NodoArbol izquierdo) {
        this.izquierdo = izquierdo;
    }

    NodoArbol getDerecho() {
        return derecho;
    }

    void setDerecho(NodoArbol derecho) {
        this.derecho = derecho;
    }
}
