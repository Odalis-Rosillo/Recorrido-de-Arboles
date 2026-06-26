package ec.edu.unl.veterinary.controller;

import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.UsuarioService;
import unl_computation.veterinary.service.RolService;
import unl_computation.veterinary.model.Usuario;
import unl_computation.veterinary.model.Rol;
import unl_computation.veterinary.model.TipoDocumento;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.HashMap;


@Named
@ViewScoped
public class AdminDashboardController implements Serializable {

    private List<Usuario> usuarios;
    private Usuario usuarioSeleccionado;
    private Usuario nuevoUsuario;
    private String searchTerm;
    private List<Rol> rolesDisponibles;
    private Rol rolSeleccionado;

    @Inject
    private UsuarioService usuarioService;

    @Inject
    private RolService rolService;

    private Map<String, String> estadisticas;

    @PostConstruct
    public void init() {
        cargarUsuarios();
        cargarEstadisticas();
        cargarRoles();
        nuevoUsuario = new Usuario();
        nuevoUsuario.setFechaRegistro(LocalDateTime.now());
    }

    private void cargarUsuarios() {
        if (searchTerm == null || searchTerm.isEmpty()) {
            usuarios = usuarioService.obtenerTodosUsuarios();
        } else {
            usuarios = usuarioService.buscarUsuarios(searchTerm);
        }
    }

    private void cargarEstadisticas() {
        estadisticas = new HashMap<>();
        long activos = usuarios.stream().filter(Usuario::isActivo).count();
        long total = usuarios.size();

        estadisticas.put("activos", String.valueOf(activos));
        estadisticas.put("total", String.valueOf(total));
        estadisticas.put("inactivos", String.valueOf(total - activos));
    }

    private void cargarRoles() {
        rolesDisponibles = rolService.obtenerRolesActivos();
    }

    public void buscar() {
        cargarUsuarios();
        cargarEstadisticas();
    }

    public void limpiarBusqueda() {
        searchTerm = null;
        cargarUsuarios();
        cargarEstadisticas();
    }

    public void guardarNuevoUsuario() {
        try {
            // Generar email institucional
            String emailInstitucional = generarEmailInstitucional(
                    nuevoUsuario.getNombres(),
                    nuevoUsuario.getApellidos()
            );
            nuevoUsuario.setEmailInstitucional(emailInstitucional);

            // Contraseña temporal
            nuevoUsuario.setPassword("Temp123");

            // Asignar rol
            if (rolSeleccionado != null) {
                nuevoUsuario.getRoles().add(rolSeleccionado);
            }

            usuarioService.crearUsuario(nuevoUsuario);

            // Limpiar y recargar
            nuevoUsuario = new Usuario();
            nuevoUsuario.setFechaRegistro(LocalDateTime.now());
            cargarUsuarios();
            cargarEstadisticas();

            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Usuario creado exitosamente",
                            null));
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error al crear usuario: " + e.getMessage(),
                            null));
        }
    }

    private String generarEmailInstitucional(String nombres, String apellidos) {
        String nombreLower = nombres.toLowerCase().split(" ")[0];
        String apellidoLower = apellidos.toLowerCase().split(" ")[0];
        return nombreLower + "." + apellidoLower + "@unl.edu.ec";
    }

    public void desactivarUsuario() {
        if (usuarioSeleccionado != null) {
            usuarioService.desactivarUsuario(usuarioSeleccionado.getId());
            cargarUsuarios();
            cargarEstadisticas();
        }
    }

    public void activarUsuario() {
        if (usuarioSeleccionado != null) {
            usuarioService.activarUsuario(usuarioSeleccionado.getId());
            cargarUsuarios();
            cargarEstadisticas();
        }
    }

    public void cambiarRolUsuario() {
        if (usuarioSeleccionado != null && rolSeleccionado != null) {
            usuarioService.cambiarRolUsuario(
                    usuarioSeleccionado.getId(),
                    rolSeleccionado
            );
            cargarUsuarios();
        }
    }

    public TipoDocumento[] getTiposDocumento() {
        return TipoDocumento.values();
    }

    // Getters y Setters
    public List<Usuario> getUsuarios() { return usuarios; }
    public void setUsuarios(List<Usuario> usuarios) { this.usuarios = usuarios; }
    public Usuario getUsuarioSeleccionado() { return usuarioSeleccionado; }
    public void setUsuarioSeleccionado(Usuario usuarioSeleccionado) { this.usuarioSeleccionado = usuarioSeleccionado; }
    public Usuario getNuevoUsuario() { return nuevoUsuario; }
    public void setNuevoUsuario(Usuario nuevoUsuario) { this.nuevoUsuario = nuevoUsuario; }
    public String getSearchTerm() { return searchTerm; }
    public void setSearchTerm(String searchTerm) { this.searchTerm = searchTerm; }
    public Map<String, String> getEstadisticas() { return estadisticas; }
    public void setEstadisticas(Map<String, String> estadisticas) { this.estadisticas = estadisticas; }
    public List<Rol> getRolesDisponibles() { return rolesDisponibles; }
    public void setRolesDisponibles(List<Rol> rolesDisponibles) { this.rolesDisponibles = rolesDisponibles; }
    public Rol getRolSeleccionado() { return rolSeleccionado; }
    public void setRolSeleccionado(Rol rolSeleccionado) { this.rolSeleccionado = rolSeleccionado; }
}