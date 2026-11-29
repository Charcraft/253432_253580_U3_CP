package tramites;

/**
 * Estatus de un trámite. El caso sólo maneja dos: pendiente y atendido.
 */
public enum EstatusTramite {

    PENDIENTE("Pendiente"),
    ATENDIDO("Atendido");

    private final String descripcion;

    EstatusTramite(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    /** Convierte la opción del menú (1 o 2) en el estatus correspondiente. */
    public static EstatusTramite desdeOpcion(int opcion) {
        return switch (opcion) {
            case 1 -> PENDIENTE;
            case 2 -> ATENDIDO;
            default -> throw new IllegalArgumentException("Estatus inválido: " + opcion);
        };
    }

    public static void mostrarOpciones() {
        System.out.println("  1) Pendiente");
        System.out.println("  2) Atendido");
    }
}
