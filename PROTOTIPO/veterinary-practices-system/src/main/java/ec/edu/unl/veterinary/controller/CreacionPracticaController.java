package ec.edu.unl.veterinary.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.PracticaService;
import unl_computation.veterinary.service.AreaService;
import unl_computation.veterinary.model.Practica;
import unl_computation.veterinary.model.Area;
import unl_computation.veterinary.model.Usuario;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;

@Named
@ViewScoped
public class CreacionPracticaController implements Serializable {

    private Practica practica;
    private List<Area> areasDisponibles;
    private LocalDate fechaSeleccionada;
    private boolean hayConflictos;
    private String nuevoTema;

    @Inject
    private PracticaService practicaService;

    @Inject
    private AreaService areaService;

    @PostConstruct
    public void init() {
        practica = new Practica();
        practica.setFecha(LocalDate.now());
        practica.setHoraInicio(LocalTime.of(8, 0));
        practica.setHoraFin(LocalTime.of(10, 0));
        practica.setFechaCreacion(LocalDateTime.now());
        practica.setTemas(new ArrayList<>());

        areasDisponibles = areaService.obtenerAreasOperativas();
    }

    public void calcularDuracion() {
        if (practica.getHoraInicio() != null && practica.getHoraFin() != null) {
            long minutos = java.time.Duration.between(
                    practica.getHoraInicio(),
                    practica.getHoraFin()
            ).toMinutes();
            practica.setDuracion((int) minutos);
        }
    }

    public void verificarConflictos() {
        if (practica.getArea() != null && practica.getFecha() != null
                && practica.getHoraInicio() != null && practica.getHoraFin() != null) {
            hayConflictos = practicaService.existeConflictoHorario(
                    practica.getArea().getId(),
                    practica.getFecha(),
                    practica.getHoraInicio(),
                    practica.getHoraFin(),
                    practica.getId()
            );

            if (hayConflictos) {
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_WARN,
                                "Conflicto de horario detectado",
                                "El área ya tiene una práctica programada en este horario"));
            }
        }
    }

    public String guardarPractica() {
        try {
            // Obtener docente de la sesión
            Usuario docente = (Usuario) FacesContext.getCurrentInstance()
                    .getExternalContext().getSessionMap().get("usuario");
            practica.setDocente(docente);

            practicaService.crearPractica(practica);

            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Práctica creada exitosamente",
                            "Enviada a revisión del Director"));

            return "/docente/mis-practicas.xhtml?faces-redirect=true";
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error al crear práctica: " + e.getMessage(),
                            null));
            return null;
        }
    }

    public void agregarTema() {
        if (nuevoTema != null && !nuevoTema.trim().isEmpty()) {
            practica.getTemas().add(nuevoTema.trim());
            nuevoTema = null;
        }
    }

    public void removerTema(int index) {
        practica.getTemas().remove(index);
    }

    // Getters y Setters
    public Practica getPractica() { return practica; }
    public void setPractica(Practica practica) { this.practica = practica; }
    public List<Area> getAreasDisponibles() { return areasDisponibles; }
    public void setAreasDisponibles(List<Area> areasDisponibles) { this.areasDisponibles = areasDisponibles; }
    public LocalDate getFechaSeleccionada() { return fechaSeleccionada; }
    public void setFechaSeleccionada(LocalDate fechaSeleccionada) { this.fechaSeleccionada = fechaSeleccionada; }
    public boolean isHayConflictos() { return hayConflictos; }
    public void setHayConflictos(boolean hayConflictos) { this.hayConflictos = hayConflictos; }
    public String getNuevoTema() { return nuevoTema; }
    public void setNuevoTema(String nuevoTema) { this.nuevoTema = nuevoTema; }
}