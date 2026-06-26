package ec.edu.unl.veterinary.model;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "areas")
@NamedQueries({
        @NamedQuery(name = "Area.findByNombre",
                query = "SELECT a FROM Area a WHERE a.nombre = :nombre"),
        @NamedQuery(name = "Area.findOperativas",
                query = "SELECT a FROM Area a WHERE a.estado = 'OPERATIVO' AND a.activo = true"),
        @NamedQuery(name = "Area.searchByNombre",
                query = "SELECT a FROM Area a WHERE LOWER(a.nombre) LIKE LOWER(:termino) OR LOWER(a.ubicacion) LIKE LOWER(:termino)")
})
public class Area {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 200)
    private String ubicacion;

    @Column(nullable = false)
    private Integer capacidad;

    @Column(length = 2000)
    private String equipamiento;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoArea estado = EstadoArea.OPERATIVO;

    @Column(nullable = false)
    private boolean activo = true;

    @OneToMany(mappedBy = "area", cascade = CascadeType.ALL)
    private Set<Practica> practicas = new HashSet<>();

    // Constructores
    public Area() {}

    public Area(String nombre, String ubicacion, Integer capacidad) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.estado = EstadoArea.OPERATIVO;
        this.activo = true;
    }

    // Métodos auxiliares
    public String getEstadoDescripcion() {
        return estado.getDescripcion();
    }

    public boolean estaOperativa() {
        return estado == EstadoArea.OPERATIVO && activo;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }

    public Integer getCapacidad() { return capacidad; }
    public void setCapacidad(Integer capacidad) { this.capacidad = capacidad; }

    public String getEquipamiento() { return equipamiento; }
    public void setEquipamiento(String equipamiento) { this.equipamiento = equipamiento; }

    public EstadoArea getEstado() { return estado; }
    public void setEstado(EstadoArea estado) { this.estado = estado; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public Set<Practica> getPracticas() { return practicas; }
    public void setPracticas(Set<Practica> practicas) { this.practicas = practicas; }
}