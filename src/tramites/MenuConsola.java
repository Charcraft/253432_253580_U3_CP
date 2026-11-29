package tramites;

import java.util.List;
import java.util.Scanner;

/**
 * Menú de consola. Aquí está todo lo que ve el usuario; el árbol no sabe
 * nada de pantallas ni de teclado.
 */
public class MenuConsola {

    private static final String SEPARADOR = "-".repeat(78);
    private static final String ENCABEZADO =
            String.format("%-6s | %-25s | %-22s | %s", "FOLIO", "NOMBRE", "TIPO", "ESTATUS");

    private final Scanner entrada;
    private final ArbolTramites arbol;

    public MenuConsola(Scanner entrada, ArbolTramites arbol) {
        this.entrada = entrada;
        this.arbol = arbol;
    }

    public void iniciar() {
        int opcion;
        do {
            mostrarMenu();
            opcion = leerEnteroEnRango("Elige una opción: ", 0, 7);
            switch (opcion) {
                case 1 -> registrarTramite();
                case 2 -> consultarTramite();
                case 3 -> listarLicencias();
                case 4 -> listarTodos();
                case 5 -> mostrarRecorridos();
                case 6 -> mostrarEstadisticas();
                case 7 -> cargarEjemplo();
                case 0 -> System.out.println("\nFin del programa.");
                default -> System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void mostrarMenu() {
        System.out.println();
        System.out.println("============================================================");
        System.out.println("   OFICINA DE TRÁMITES - ÁRBOL BINARIO DE BÚSQUEDA");
        System.out.println("============================================================");
        System.out.println("  1) Registrar un nuevo trámite");
        System.out.println("  2) Consultar el estado de un trámite (por folio)");
        System.out.println("  3) Listar sólo licencias de conducir");
        System.out.println("  4) Listar todos los trámites (ordenados por folio)");
        System.out.println("  5) Ver los recorridos del árbol (pre/in/postorden)");
        System.out.println("  6) Ver estadísticas del árbol");
        System.out.println("  7) Cargar datos de ejemplo");
        System.out.println("  0) Salir");
        System.out.println("------------------------------------------------------------");
    }

    private void registrarTramite() {
        System.out.println("\n--- REGISTRAR NUEVO TRÁMITE ---");
        int folio = leerEnteroPositivo("Folio: ");

        if (arbol.contiene(folio)) {
            System.out.println("Ya hay un trámite con el folio " + folio + ".");
            return;
        }

        String nombre = leerTexto("Nombre de la persona: ");

        System.out.println("Tipo de trámite:");
        TipoTramite.mostrarOpciones();
        TipoTramite tipo = TipoTramite.desdeOpcion(
                leerEnteroEnRango("Selecciona el tipo (1-3): ", 1, 3));

        System.out.println("Estatus inicial:");
        EstatusTramite.mostrarOpciones();
        EstatusTramite estatus = EstatusTramite.desdeOpcion(
                leerEnteroEnRango("Selecciona el estatus (1-2): ", 1, 2));

        arbol.insertar(new Tramite(folio, nombre, tipo, estatus));
        System.out.println("Trámite registrado.");
    }

    private void consultarTramite() {
        System.out.println("\n--- CONSULTAR TRÁMITE ---");
        int folio = leerEnteroPositivo("Folio a consultar: ");
        Tramite encontrado = arbol.buscar(folio);

        if (encontrado == null) {
            System.out.println("No existe el folio " + folio + ".");
            return;
        }

        System.out.println();
        imprimirLista("Trámite encontrado", List.of(encontrado));
    }

    private void listarLicencias() {
        System.out.println("\n--- LICENCIAS DE CONDUCIR ---");
        imprimirLista("Trámites de licencia de conducir",
                arbol.listarPorTipo(TipoTramite.LICENCIA_CONDUCIR));
    }

    private void listarTodos() {
        System.out.println("\n--- TODOS LOS TRÁMITES (ORDEN POR FOLIO) ---");
        imprimirLista("Listado general", arbol.recorridoInorden());
    }

    private void mostrarRecorridos() {
        System.out.println("\n--- RECORRIDOS DEL ÁRBOL ---");

        System.out.println("\nPreorden (raíz, izquierda, derecha):");
        imprimirLista("Preorden", arbol.recorridoPreorden());

        System.out.println("\nInorden (izquierda, raíz, derecha). Queda ordenado por folio:");
        imprimirLista("Inorden", arbol.recorridoInorden());

        System.out.println("\nPostorden (izquierda, derecha, raíz):");
        imprimirLista("Postorden", arbol.recorridoPostorden());
    }

    private void mostrarEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS ---");

        if (arbol.estaVacio()) {
            System.out.println("El árbol está vacío.");
            return;
        }

        int atendidos = 0;
        int pendientes = 0;
        for (Tramite tramite : arbol.recorridoInorden()) {
            if (tramite.estaAtendido()) {
                atendidos++;
            } else {
                pendientes++;
            }
        }

        System.out.println("Total de trámites : " + arbol.getTotalNodos());
        System.out.println("Altura del árbol  : " + arbol.altura());
        System.out.println("Atendidos         : " + atendidos);
        System.out.println("Pendientes        : " + pendientes);
        System.out.println("Licencias         : "
                + arbol.listarPorTipo(TipoTramite.LICENCIA_CONDUCIR).size());
    }

    /**
     * Carga ocho trámites para poder probar el programa sin capturar todo
     * a mano. Si algún folio ya existe, simplemente no se duplica.
     *
     * El orden del arreglo no es el orden de los folios a propósito. Si se
     * insertaran de menor a mayor, cada nodo quedaría sólo a la derecha y el
     * árbol se volvería una lista (altura 8). Insertándolos mezclados, la
     * altura baja a 4.
     */
    private void cargarEjemplo() {
        System.out.println("\n--- DATOS DE EJEMPLO ---");

        Tramite[] ejemplos = {
                new Tramite(1005, "Sofía Díaz", TipoTramite.PERMISO_NEGOCIO, EstatusTramite.PENDIENTE),
                new Tramite(1002, "Luis Hernández", TipoTramite.PERMISO_NEGOCIO, EstatusTramite.ATENDIDO),
                new Tramite(1008, "Raúl Castillo", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.ATENDIDO),
                new Tramite(1001, "Ana López", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.PENDIENTE),
                new Tramite(1004, "Pedro Ramírez", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.ATENDIDO),
                new Tramite(1007, "Elena Ruiz", TipoTramite.PAGO_PREDIAL, EstatusTramite.ATENDIDO),
                new Tramite(1003, "María Gómez", TipoTramite.PAGO_PREDIAL, EstatusTramite.PENDIENTE),
                new Tramite(1006, "Jorge Méndez", TipoTramite.LICENCIA_CONDUCIR, EstatusTramite.PENDIENTE)
        };

        int insertados = 0;
        for (Tramite tramite : ejemplos) {
            if (arbol.insertar(tramite)) {
                insertados++;
            }
        }

        System.out.println("Se insertaron " + insertados + " trámites.");
        if (insertados < ejemplos.length) {
            System.out.println("Los folios repetidos no se volvieron a insertar.");
        }
    }

    private void imprimirLista(String titulo, List<Tramite> lista) {
        System.out.println(titulo);
        System.out.println(SEPARADOR);

        if (lista.isEmpty()) {
            System.out.println("(Sin trámites)");
            System.out.println(SEPARADOR);
            return;
        }

        System.out.println(ENCABEZADO);
        System.out.println(SEPARADOR);
        for (Tramite tramite : lista) {
            System.out.println(tramite);
        }
        System.out.println(SEPARADOR);
        System.out.println("Total: " + lista.size());
    }

    /**
     * Leemos con nextLine y convertimos a número. Si se usara nextInt
     * quedaría un salto de línea pendiente y el siguiente nextLine leería
     * vacío; es el error clásico con Scanner.
     */
    private int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String linea = entrada.nextLine().trim();
            try {
                return Integer.parseInt(linea);
            } catch (NumberFormatException e) {
                System.out.println("Escribe un número entero.");
            }
        }
    }

    private int leerEnteroEnRango(String mensaje, int minimo, int maximo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("El valor debe estar entre " + minimo + " y " + maximo + ".");
        }
    }

    private int leerEnteroPositivo(String mensaje) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor > 0) {
                return valor;
            }
            System.out.println("El folio debe ser mayor que cero.");
        }
    }

    private String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = entrada.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El texto no puede quedar vacío.");
        }
    }
}
