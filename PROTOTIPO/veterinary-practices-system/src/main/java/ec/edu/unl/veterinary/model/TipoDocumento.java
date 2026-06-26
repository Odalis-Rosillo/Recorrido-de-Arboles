package ec.edu.unl.veterinary.model;

public enum TipoDocumento {
    CEDULA("Cédula"),
    PASAPORTE("Pasaporte");

    private final String descripcion;

    TipoDocumento(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }
}