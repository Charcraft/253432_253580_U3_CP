package tramites;

/**
 * Los tres tipos de trámite del caso. El texto entre paréntesis es el que
 * se muestra en pantalla.
 */
public enum TipoTramite {

    LICENCIA_CONDUCIR("Licencia de conducir"),
    PERMISO_NEGOCIO("Permiso para negocio"),
    PAGO_PREDIAL("Pago de predial");

    private final String descripcion;

    TipoTramite(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /** Traduce el número que escribe el usuario (1, 2 o 3) al tipo correspondiente. */
    public static TipoTramite desdeOpcion(int opcion) {
        return switch (opcion) {
            case 1 -> LICENCIA_CONDUCIR;
            case 2 -> PERMISO_NEGOCIO;
            case 3 -> PAGO_PREDIAL;
            default -> throw new IllegalArgumentException("Tipo de trámite inválido: " + opcion);
        };
    }

    public static void mostrarOpciones() {
        System.out.println("  1) Licencia de conducir");
        System.out.println("  2) Permiso para negocio");
        System.out.println("  3) Pago de predial");
    }
}
