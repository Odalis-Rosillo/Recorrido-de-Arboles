package ec.edu.unl.veterinary.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.PracticaService;
import unl_computation.veterinary.model.Practica;
import unl_computation.veterinary.model.EstadoPractica;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class RevisionPracticasController implements Serializable {

    private List<Practica> practicasPendientes;
    private Practica practicaSeleccionada;
    private String motivoRechazo;

    @Inject
    private PracticaService practicaService;

    @PostConstruct
    public void init() {
        cargarPracticasPendientes();
    }

    private void cargarPracticasPendientes() {
        practicasPendientes = practicaService.obtenerPracticasPorEstado(
                EstadoPractica.EN_REVISION);
    }

    public void seleccionarPractica(Practica practica) {
        this.practicaSeleccionada = practica;
    }

    public void aprobarPractica() {
        if (practicaSeleccionada != null) {
            try {
                practicaService.aprobarPractica(practicaSeleccionada.getId());
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_INFO,
                                "Práctica aprobada",
                                "Notificación enviada al docente"));

                cargarPracticasPendientes();
                practicaSeleccionada = null;
            } catch (Exception e) {
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_ERROR,
                                "Error al aprobar práctica",
                                e.getMessage()));
            }
        }
    }

    public void rechazarPractica() {
        if (practicaSeleccionada != null &&
                motivoRechazo != null && !motivoRechazo.trim().isEmpty()) {
            try {
                practicaService.rechazarPractica(
                        practicaSeleccionada.getId(),
                        motivoRechazo.trim());

                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_INFO,
                                "Práctica rechazada",
                                "Notificación enviada al docente"));

                cargarPracticasPendientes();
                practicaSeleccionada = null;
                motivoRechazo = null;
            } catch (Exception e) {
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_ERROR,
                                "Error al rechazar práctica",
                                e.getMessage()));
            }
        } else {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_WARN,
                            "Debe ingresar un motivo para rechazar",
                            null));
        }
    }

    // Getters y Setters
    public List<Practica> getPracticasPendientes() { return practicasPendientes; }
    public void setPracticasPendientes(List<Practica> practicasPendientes) { this.practicasPendientes = practicasPendientes; }
    public Practica getPracticaSeleccionada() { return practicaSeleccionada; }
    public void setPracticaSeleccionada(Practica practicaSeleccionada) { this.practicaSeleccionada = practicaSeleccionada; }
    public String getMotivoRechazo() { return motivoRechazo; }
    public void setMotivoRechazo(String motivoRechazo) { this.motivoRechazo = motivoRechazo; }
}