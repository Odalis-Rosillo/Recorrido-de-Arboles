package ec.edu.unl.veterinary.model;

public enum EstadoArea {
    OPERATIVO("Operativo", "success"),
    EN_MANTENIMIENTO("En Mantenimiento", "warning");

    private final String descripcion;
    private final String severidad;

    EstadoArea(String descripcion, String severidad) {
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