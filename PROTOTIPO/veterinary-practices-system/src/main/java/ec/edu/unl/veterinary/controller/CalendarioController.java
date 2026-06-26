package ec.edu.unl.veterinary.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.PracticaService;
import unl_computation.veterinary.service.AreaService;
import unl_computation.veterinary.service.UsuarioService;
import unl_computation.veterinary.model.Practica;
import unl_computation.veterinary.model.Area;
import unl_computation.veterinary.model.Usuario;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.DayOfWeek;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;

@Named
@ViewScoped
public class CalendarioController implements Serializable {

    private LocalDate inicioSemana;
    private LocalDate finSemana;
    private List<LocalDate> diasSemana;
    private Map<String, List<Practica>> practicasPorDiaHora;
    private List<Integer> horas;
    private Long filtroAreaId;
    private Long filtroDocenteId;
    private List<Area> areas;
    private List<Usuario> docentes;

    @Inject
    private PracticaService practicaService;

    @Inject
    private AreaService areaService;

    @Inject
    private UsuarioService usuarioService;

    private static final DateTimeFormatter DATE_FORMATTER =
            DateTimeFormatter.ofPattern("dd/MM");

    @PostConstruct
    public void init() {
        LocalDate hoy = LocalDate.now();
        inicioSemana = hoy.with(DayOfWeek.MONDAY);
        finSemana = inicioSemana.plusDays(4); // Lunes a Viernes

        generarDiasSemana();
        generarHoras();
        cargarAreas();
        cargarDocentes();
        cargarPracticas();
    }

    private void generarDiasSemana() {
        diasSemana = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            diasSemana.add(inicioSemana.plusDays(i));
        }
    }

    private void generarHoras() {
        horas = new ArrayList<>();
        for (int i = 8; i <= 18; i++) {
            horas.add(i);
        }
    }

    private void cargarAreas() {
        areas = areaService.obtenerAreasOperativas();
    }

    private void cargarDocentes() {
        docentes = usuarioService.obtenerUsuariosPorRol("DOCENTE");
    }

    public void cargarPracticas() {
        practicasPorDiaHora = new HashMap<>();

        List<Practica> practicas = practicaService.obtenerPracticasParaCalendario(
                inicioSemana, finSemana, filtroDocenteId, filtroAreaId);

        for (Practica practica : practicas) {
            String clave = generarClave(practica.getFecha(), practica.getHoraInicio().getHour());
            practicasPorDiaHora.computeIfAbsent(clave, k -> new ArrayList<>()).add(practica);
        }
    }

    private String generarClave(LocalDate fecha, int hora) {
        return fecha.toString() + "_" + hora;
    }

    public List<Practica> getPracticasPorHoraYDia(int hora, int diaIndex) {
        if (diaIndex >= diasSemana.size()) return new ArrayList<>();

        LocalDate fecha = diasSemana.get(diaIndex);
        String clave = fecha.toString() + "_" + hora;

        return practicasPorDiaHora.getOrDefault(clave, new ArrayList<>());
    }

    public void semanaAnterior() {
        inicioSemana = inicioSemana.minusWeeks(1);
        finSemana = finSemana.minusWeeks(1);
        generarDiasSemana();
        cargarPracticas();
    }

    public void semanaSiguiente() {
        inicioSemana = inicioSemana.plusWeeks(1);
        finSemana = finSemana.plusWeeks(1);
        generarDiasSemana();
        cargarPracticas();
    }

    public void irAHoy() {
        LocalDate hoy = LocalDate.now();
        inicioSemana = hoy.with(DayOfWeek.MONDAY);
        finSemana = inicioSemana.plusDays(4);
        generarDiasSemana();
        cargarPracticas();
    }

    public void aplicarFiltros() {
        cargarPracticas();
    }

    public String getNombreDia(int index) {
        String[] nombres = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes"};
        return index < nombres.length ? nombres[index] : "";
    }

    public String getFechaFormateada(int index) {
        return diasSemana.get(index).format(DATE_FORMATTER);
    }

    // Getters y Setters
    public List<LocalDate> getDias() { return diasSemana; }
    public List<Integer> getHoras() { return horas; }
    public LocalDate getInicioSemana() { return inicioSemana; }
    public void setInicioSemana(LocalDate inicioSemana) { this.inicioSemana = inicioSemana; }
    public LocalDate getFinSemana() { return finSemana; }
    public void setFinSemana(LocalDate finSemana) { this.finSemana = finSemana; }
    public Long getFiltroAreaId() { return filtroAreaId; }
    public void setFiltroAreaId(Long filtroAreaId) { this.filtroAreaId = filtroAreaId; }
    public Long getFiltroDocenteId() { return filtroDocenteId; }
    public void setFiltroDocenteId(Long filtroDocenteId) { this.filtroDocenteId = filtroDocenteId; }
    public List<Area> getAreas() { return areas; }
    public void setAreas(List<Area> areas) { this.areas = areas; }
    public List<Usuario> getDocentes() { return docentes; }
    public void setDocentes(List<Usuario> docentes) { this.docentes = docentes; }
}