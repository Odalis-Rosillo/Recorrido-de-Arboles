package ec.edu.unl.veterinary.model;

public enum EstadoPractica {
    EN_REVISION("En Revisión", "warning"),
    APROBADA("Aprobada", "success"),
    RECHAZADA("Rechazada", "danger"),
    CANCELADA("Cancelada", "secondary"),
    FINALIZADA("Finalizada", "info");

    private final String descripcion;
    private final String severidad; // Para PrimeFaces

    EstadoPractica(String descripcion, String severidad) {
        this.descripcion = descripcion;
        this.severidad = severidad;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getSeveridad() {
        return severidad;
    }
}