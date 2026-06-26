package ec.edu.unl.veterinary.model;

public enum EstadoSolicitudInsumo {
    PENDIENTE("Pendiente"),
    APROBADA("Aprobada"),
    RECHAZADA("Rechazada"),
    STOCK_COMPROMETIDO("Stock Comprometido"),
    NO_DISPONIBLE("No Disponible");

    private final String descripcion;

    EstadoSolicitudInsumo(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}