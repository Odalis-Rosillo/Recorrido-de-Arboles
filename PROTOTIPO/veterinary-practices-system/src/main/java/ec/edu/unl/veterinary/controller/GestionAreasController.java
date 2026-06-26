package ec.edu.unl.veterinary.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.AreaService;
import unl_computation.veterinary.model.Area;
import unl_computation.veterinary.model.EstadoArea;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class GestionAreasController implements Serializable {

    private List<Area> areas;
    private Area areaSeleccionada;
    private Area nuevaArea;
    private String searchTerm;

    @Inject
    private AreaService areaService;

    @PostConstruct
    public void init() {
        cargarAreas();
        nuevaArea = new Area();
    }

    private void cargarAreas() {
        if (searchTerm == null || searchTerm.isEmpty()) {
            areas = areaService.obtenerTodasAreas();
        } else {
            areas = areaService.buscarAreas(searchTerm);
        }
    }

    public void guardarNuevaArea() {
        try {
            areaService.crearArea(nuevaArea);
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Área creada exitosamente",
                            null));

            nuevaArea = new Area();
            cargarAreas();
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error al crear área: " + e.getMessage(),
                            null));
        }
    }

    public void actualizarArea() {
        if (areaSeleccionada != null) {
            try {
                areaService.actualizarArea(areaSeleccionada);
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_INFO,
                                "Área actualizada",
                                null));
                cargarAreas();
            } catch (Exception e) {
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_ERROR,
                                "Error al actualizar área",
                                e.getMessage()));
            }
        }
    }

    public void desactivarArea() {
        if (areaSeleccionada != null) {
            areaSeleccionada.setActivo(false);
            actualizarArea();
        }
    }

    public void cambiarEstadoMantenimiento() {
        if (areaSeleccionada != null) {
            if (areaSeleccionada.getEstado() == EstadoArea.OPERATIVO) {
                areaSeleccionada.setEstado(EstadoArea.EN_MANTENIMIENTO);
            } else {
                areaSeleccionada.setEstado(EstadoArea.OPERATIVO);
            }
            actualizarArea();
        }
    }

    public void buscar() {
        cargarAreas();
    }

    public void limpiarBusqueda() {
        searchTerm = null;
        cargarAreas();
    }

    public EstadoArea[] getEstadosArea() {
        return EstadoArea.values();
    }

    // Getters y Setters
    public List<Area> getAreas() { return areas; }
    public void setAreas(List<Area> areas) { this.areas = areas; }
    public Area getAreaSeleccionada() { return areaSeleccionada; }
    public void setAreaSeleccionada(Area areaSeleccionada) { this.areaSeleccionada = areaSeleccionada; }
    public Area getNuevaArea() { return nuevaArea; }
    public void setNuevaArea(Area nuevaArea) { this.nuevaArea = nuevaArea; }
    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }
}