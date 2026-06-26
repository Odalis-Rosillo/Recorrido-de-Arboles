package ec.edu.unl.veterinary.model;

import ec.edu.unl.veterinary.model.Practica;
import ec.edu.unl.veterinary.model.Rol;
import ec.edu.unl.veterinary.model.TipoDocumento;
import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "usuarios")
@NamedQueries({
        @NamedQuery(name = "Usuario.findByEmail",
                query = "SELECT u FROM Usuario u WHERE u.emailInstitucional = :email"),
        @NamedQuery(name = "Usuario.findByIdentificacion",
                query = "SELECT u FROM Usuario u WHERE u.numeroIdentificacion = :numero"),
        @NamedQuery(name = "Usuario.findByApellido",
                query = "SELECT u FROM Usuario u WHERE LOWER(u.apellidos) LIKE LOWER(:apellido)"),
        @NamedQuery(name = "Usuario.findByRol",
                query = "SELECT u FROM Usuario u JOIN u.roles r WHERE r.nombre = :rolNombre AND u.activo = true")
})
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_documento", nullable = false)
    @Enumerated(EnumType.STRING)
    private TipoDocumento tipoDocumento;

    @Column(name = "numero_identificacion", unique = true, nullable = false, length = 20)
    private String numeroIdentificacion;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(nullable = false, length = 100)
    private String apellidos;

    @Column(name = "email_personal", nullable = false, length = 200)
    private String emailPersonal;

    @Column(name = "email_institucional", unique = true, nullable = false, length = 200)
    private String emailInstitucional;

    @Column(nullable = false, length = 255)
    private String password;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDateTime fechaRegistro;

    @Column(nullable = false)
    private boolean activo = true;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "usuarios_roles",
            joinColumns = @JoinColumn(name = "usuario_id"),
            inverseJoinColumns = @JoinColumn(name = "rol_id")
    )
    private Set<Rol> roles = new HashSet<>();

    @OneToMany(mappedBy = "docente", cascade = CascadeType.ALL)
    private Set<Practica> practicas = new HashSet<>();

    // Constructores
    public Usuario() {
        this.fechaRegistro = LocalDateTime.now();
    }

    public Usuario(String nombres, String apellidos, String emailInstitucional) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.emailInstitucional = emailInstitucional;
        this.fechaRegistro = LocalDateTime.now();
        this.activo = true;
    }

    // Métodos auxiliares
    public String getNombreCompleto() {
        return nombres + " " + apellidos;
    }

    public boolean tieneRol(String rolNombre) {
        return roles.stream().anyMatch(r -> r.getNombre().equals(rolNombre));
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public TipoDocumento getTipoDocumento() { return tipoDocumento; }
    public void setTipoDocumento(TipoDocumento tipoDocumento) { this.tipoDocumento = tipoDocumento; }

    public String getNumeroIdentificacion() { return numeroIdentificacion; }
    public void setNumeroIdentificacion(String numeroIdentificacion) { this.numeroIdentificacion = numeroIdentificacion; }

    public String getNombres() { return nombres; }
    public void setNombres(String nombres) { this.nombres = nombres; }

    public String getApellidos() { return apellidos; }
    public void setApellidos(String apellidos) { this.apellidos = apellidos; }

    public String getEmailPersonal() { return emailPersonal; }
    public void setEmailPersonal(String emailPersonal) { this.emailPersonal = emailPersonal; }

    public String getEmailInstitucional() { return emailInstitucional; }
    public void setEmailInstitucional(String emailInstitucional) { this.emailInstitucional = emailInstitucional; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public LocalDateTime getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDateTime fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }

    public Set<Rol> getRoles() { return roles; }
    public void setRoles(Set<Rol> roles) { this.roles = roles; }

    public Set<Practica> getPracticas() { return practicas; }
    public void setPracticas(Set<Practica> practicas) { this.practicas = practicas; }
}