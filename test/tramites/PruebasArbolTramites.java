package tramites;

import java.util.List;

/**
 * Pruebas del árbol sin usar librerías externas. Se ejecutan con:
 *
 *   javac -encoding UTF-8 -d out src/tramites/*.java
 *   javac -encoding UTF-8 -cp out -d out-test test/tramites/*.java
 *   java -cp "out;out-test" tramites.PruebasArbolTramites
 *
 * En Linux/Mac el separador del classpath es ":" en lugar de ";".
 */
public final class PruebasArbolTramites {

    private static int pruebasEjecutadas;

    private PruebasArbolTramites() {
    }

    public static void main(String[] args) {
        probarArbolVacio();
        probarInsercionYOrden();
        probarFolioDuplicado();
        probarBusqueda();
        probarFiltroDeLicencias();
        probarAltura();
        probarRecorridos();

        System.out.println("OK: " + pruebasEjecutadas + " pruebas pasaron.");
    }

    private static void probarArbolVacio() {
        ArbolTramites arbol = new ArbolTramites();
        afirmar(arbol.estaVacio(), "un árbol nuevo debe estar vacío");
        afirmar(arbol.getTotalNodos() == 0, "un árbol nuevo debe tener 0 nodos");
        afirmar(arbol.altura() == 0, "un árbol vacío tiene altura 0");
        afirmar(arbol.buscar(1001) == null, "buscar en un árbol vacío devuelve null");
    }

    private static void probarInsercionYOrden() {
        ArbolTramites arbol = crearArbolDeEjemplo();
        afirmar(arbol.getTotalNodos() == 8, "deben quedar 8 trámites");

        List<Tramite> enOrden = arbol.recorridoInorden();
        int[] foliosEsperados = {1001, 1002, 1003, 1004, 1005, 1006, 1007, 1008};
        afirmar(enOrden.size() == foliosEsperados.length, "inorden debe devolver 8 elementos");
        for (int i = 0; i < foliosEsperados.length; i++) {
            afirmar(enOrden.get(i).getFolio() == foliosEsperados[i],
                    "el folio en la posición " + i + " debe ser " + foliosEsperados[i]);
        }
    }

    private static void probarFolioDuplicado() {
        ArbolTramites arbol = crearArbolDeEjemplo();
        Tramite repetido = new Tramite(1005, "Otra persona",
                TipoTramite.PAGO_PREDIAL, EstatusTramite.PENDIENTE);

        afirmar(!arbol.insertar(repetido), "no se debe insertar un folio repetido");
        afirmar(arbol.getTotalNodos() == 8, "el total no debe cambiar con el duplicado");
        afirmar(arbol.buscar(1005).getNombrePersona().equals("Sofía Díaz"),
                "el trámite original no debe reemplazarse");
    }

    private static void probarBusqueda() {
        ArbolTramites arbol = crearArbolDeEjemplo();

        Tramite encontrado = arbol.buscar(1004);
        afirmar(encontrado != null, "el folio 1004 debe existir");
        afirmar(encontrado.getNombrePersona().equals("Pedro Ramírez"),
                "el nombre del folio 1004 debe coincidir");
        afirmar(encontrado.estaAtendido(), "el folio 1004 está atendido");

        afirmar(arbol.buscar(9999) == null, "un folio inexistente debe devolver null");
        afirmar(arbol.contiene(1008), "contiene(1008) debe ser true");
        afirmar(!arbol.contiene(2000), "contiene(2000) debe ser false");
    }

    private static void probarFiltroDeLicencias() {
        ArbolTramites arbol = crearArbolDeEjemplo();
        List<Tramite> licencias = arbol.listarPorTipo(TipoTramite.LICENCIA_CONDUCIR);

        afirmar(licencias.size() == 4, "deben ser 4 licencias de conducir");
        int[] foliosEsperados = {1001, 1004, 1006, 1008};
        for (int i = 0; i < foliosEsperados.length; i++) {
            afirmar(licencias.get(i).getFolio() == foliosEsperados[i],
                    "la licencia " + i + " debe ser el folio " + foliosEsperados[i]);
            afirmar(licencias.get(i).getTipo() == TipoTramite.LICENCIA_CONDUCIR,
                    "todos los elementos deben ser licencias");
        }
    }

    private static void probarAltura() {
        ArbolTramites arbol = crearArbolDeEjemplo();
        afirmar(arbol.altura() == 4, "el árbol de ejemplo debe tener altura 4");
    }

    private static void probarRecorridos() {
        ArbolTramites arbol = crearArbolDeEjemplo();

        int[] preorden = {1005, 1002, 1001, 1004, 1003, 1008, 1007, 1006};
        int[] postorden = {1001, 1003, 1004, 1002, 1006, 1007, 1008, 1005};

        List<Tramite> pre = arbol.recorridoPreorden();
        List<Tramite> post = arbol.recorridoPostorden();

        for (int i = 0; i < preorden.length; i++) {
            afirmar(pre.get(i).getFolio() == preorden[i],
                    "preorden[" + i + "] debe ser " + preorden[i]);
            afirmar(post.get(i).getFolio() == postorden[i],
                    "postorden[" + i + "] debe ser " + postorden[i]);
        }
    }

    /**
     * Inserta los mismos ocho folios que usa el menú, pero en desorden,
     * para comprobar que el árbol los acomoda solo.
     */
    private static ArbolTramites crearArbolDeEjemplo() {
        ArbolTramites arbol = new ArbolTramites();
        arbol.insertar(new Tramite(1005, "Sofía Díaz", TipoTramite.PERMISO_NEGOCIO, EstatusTramite.PENDIENTE));
        arbol.insertar(new Tramite(1002, "Luis Hernández", TipoTramite.PERMISO_NEGOCIO, EstatusTramite.ATENDIDO));
        arbol.insertar(new Tramite(1008, "Raúl Castillo", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.ATENDIDO));
        arbol.insertar(new Tramite(1001, "Ana López", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.PENDIENTE));
        arbol.insertar(new Tramite(1004, "Pedro Ramírez", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.ATENDIDO));
        arbol.insertar(new Tramite(1007, "Elena Ruiz", TipoTramite.PAGO_PREDIAL, EstatusTramite.ATENDIDO));
        arbol.insertar(new Tramite(1003, "María Gómez", TipoTramite.PAGO_PREDIAL, EstatusTramite.PENDIENTE));
        arbol.insertar(new Tramite(1006, "Jorge Méndez", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.PENDIENTE));
        return arbol;
    }

    private static void afirmar(boolean condicion, String mensaje) {
        pruebasEjecutadas++;
        if (!condicion) {
            throw new AssertionError("Falló: " + mensaje);
        }
    }
}
