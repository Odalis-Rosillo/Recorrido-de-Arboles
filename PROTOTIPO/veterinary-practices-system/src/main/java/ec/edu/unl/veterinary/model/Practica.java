package ec.edu.unl.veterinary.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "practicas")
@NamedQueries({
        @NamedQuery(name = "Practica.findByEstado",
                query = "SELECT p FROM Practica p WHERE p.estado = :estado"),
        @NamedQuery(name = "Practica.findByDocente",
                query = "SELECT p FROM Practica p WHERE p.docente.id = :docenteId"),
        @NamedQuery(name = "Practica.findByFechaRange",
                query = "SELECT p FROM Practica p WHERE p.fecha BETWEEN :start AND :end"),
        @NamedQuery(name = "Practica.findConflictos",
                query = "SELECT p FROM Practica p WHERE p.area.id = :areaId " +
                        "AND p.fecha = :fecha " +
                        "AND ((p.horaInicio < :horaFin AND p.horaFin > :horaInicio) " +
                        "AND p.id != :practicaId " +
                        "AND p.estado NOT IN ('CANCELADA', 'RECHAZADA'))"),
        @NamedQuery(name = "Practica.findAprobadasPorFecha",
                query = "SELECT p FROM Practica p WHERE p.fecha = :fecha " +
                        "AND p.estado = 'APROBADA'")
})
public class Practica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "docente_id", nullable = false)
    private Usuario docente;

    @ManyToOne
    @JoinColumn(name = "area_id", nullable = false)
    private Area area;

    @Column(nullable = false)
    private LocalDate fecha;

    @Column(name = "hora_inicio", nullable = false)
    private LocalTime horaInicio;

    @Column(name = "hora_fin", nullable = false)
    private LocalTime horaFin;

    @Column(nullable = false)
    private Integer duracion; // en minutos

    @Column(nullable = false, length = 200)
    private String asignatura;

    @Column(length = 10)
    private String paralelo;

    @Column(nullable = false, length = 20)
    private String ciclo;

    @Column(name = "codigo_institucional", length = 50)
    private String codigoInstitucional;

    @ElementCollection
    @CollectionTable(name = "practica_temas",
            joinColumns = @JoinColumn(name = "practica_id"))
    @Column(name = "tema", length = 500)
    private List<String> temas = new ArrayList<>();

    @Column(length = 2000)
    private String objetivos;

    @Column(length = 4000)
    private String procedimiento;

    @Column(name = "resultados_esperados", length = 1000)
    private String resultadosEsperados;

    @Column(length = 1000)
    private String observaciones;

    @Column(nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private EstadoPractica estado = EstadoPractica.EN_REVISION;

    @Column(name = "fecha_creacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion;

    @Column(name = "motivo_rechazo", length = 1000)
    private String motivoRechazo;

    @Column(name = "justificacion_cancelacion", length = 1000)
    private String justificacionCancelacion;

    @OneToMany(mappedBy = "practica", cascade = CascadeType.ALL)
    private List<SolicitudInsumo> solicitudesInsumos = new ArrayList<>();

    // Constructores
    public Practica() {
        this.fechaCreacion = LocalDateTime.now();
    }

    // Métodos auxiliares
    public String getHorarioFormateado() {
        return horaInicio.toString() + " - " + horaFin.toString();
    }

    public boolean esAprobada() {
        return estado == EstadoPractica.APROBADA;
    }

    public boolean puedeCancelar() {
        return estado == EstadoPractica.APROBADA &&
                fecha.isAfter(LocalDate.now());
    }

    public boolean puedeEditar() {
        return estado == EstadoPractica.RECHAZADA ||
                estado == EstadoPractica.EN_REVISION;
    }

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Usuario getDocente() { return docente; }
    public void setDocente(Usuario docente) { this.docente = docente; }

    public Area getArea() { return area; }
    public void setArea(Area area) { this.area = area; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public LocalTime getHoraInicio() { return horaInicio; }
    public void setHoraInicio(LocalTime horaInicio) { this.horaInicio = horaInicio; }

    public LocalTime getHoraFin() { return horaFin; }
    public void setHoraFin(LocalTime horaFin) { this.horaFin = horaFin; }

    public Integer getDuracion() { return duracion; }
    public void setDuracion(Integer duracion) { this.duracion = duracion; }

    public String getAsignatura() { return asignatura; }
    public void setAsignatura(String asignatura) { this.asignatura = asignatura; }

    public String getParalelo() { return paralelo; }
    public void setParalelo(String paralelo) { this.paralelo = paralelo; }

    public String getCiclo() { return ciclo; }
    public void setCiclo(String ciclo) { this.ciclo = ciclo; }

    public String getCodigoInstitucional() { return codigoInstitucional; }
    public void setCodigoInstitucional(String codigoInstitucional) { this.codigoInstitucional = codigoInstitucional; }

    public List<String> getTemas() { return temas; }
    public void setTemas(List<String> temas) { this.temas = temas; }

    public String getObjetivos() { return objetivos; }
    public void setObjetivos(String objetivos) { this.objetivos = objetivos; }

    public String getProcedimiento() { return procedimiento; }
    public void setProcedimiento(String procedimiento) { this.procedimiento = procedimiento; }

    public String getResultadosEsperados() { return resultadosEsperados; }
    public void setResultadosEsperados(String resultadosEsperados) { this.resultadosEsperados = resultadosEsperados; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    public EstadoPractica getEstado() { return estado; }
    public void setEstado(EstadoPractica estado) { this.estado = estado; }

    public LocalDateTime getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(LocalDateTime fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public LocalDateTime getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(LocalDateTime fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }

    public String getMotivoRechazo() { return motivoRechazo; }
    public void setMotivoRechazo(String motivoRechazo) { this.motivoRechazo = motivoRechazo; }

    public String getJustificacionCancelacion() { return justificacionCancelacion; }
    public void setJustificacionCancelacion(String justificacionCancelacion) { this.justificacionCancelacion = justificacionCancelacion; }

    public List<SolicitudInsumo> getSolicitudesInsumos() { return solicitudesInsumos; }
    public void setSolicitudesInsumos(List<SolicitudInsumo> solicitudesInsumos) { this.solicitudesInsumos = solicitudesInsumos; }
}