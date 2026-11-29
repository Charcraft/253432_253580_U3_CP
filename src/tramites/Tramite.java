package tramites;

import java.util.Objects;

/**
 * Datos de un trámite: folio, nombre de la persona, tipo y estatus.
 *
 * El folio es la clave con la que se ordena el árbol, así que no se puede
 * repetir. El estatus sí puede cambiar después de registrar el trámite.
 */
public final class Tramite {

    private final int folio;
    private final String nombrePersona;
    private final TipoTramite tipo;
    private EstatusTramite estatus;

    public Tramite(int folio, String nombrePersona, TipoTramite tipo, EstatusTramite estatus) {
        if (folio <= 0) {
            throw new IllegalArgumentException("El folio debe ser positivo.");
        }
        if (nombrePersona == null || nombrePersona.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ir vacío.");
        }
        this.folio = folio;
        this.nombrePersona = nombrePersona.trim();
        this.tipo = Objects.requireNonNull(tipo, "Falta el tipo de trámite.");
        this.estatus = Objects.requireNonNull(estatus, "Falta el estatus.");
    }

    public int getFolio() {
        return folio;
    }

    public String getNombrePersona() {
        return nombrePersona;
    }

    public TipoTramite getTipo() {
        return tipo;
    }

    public EstatusTramite getEstatus() {
        return estatus;
    }

    public void setEstatus(EstatusTramite nuevoEstatus) {
        this.estatus = Objects.requireNonNull(nuevoEstatus, "Falta el estatus.");
    }

    public boolean estaAtendido() {
        return estatus == EstatusTramite.ATENDIDO;
    }

    /** Formato de una fila de la tabla en consola. */
    @Override
    public String toString() {
        return String.format("%-6d | %-25s | %-22s | %s",
                folio,
                nombrePersona,
                tipo.getDescripcion(),
                estatus.getDescripcion());
    }
}
