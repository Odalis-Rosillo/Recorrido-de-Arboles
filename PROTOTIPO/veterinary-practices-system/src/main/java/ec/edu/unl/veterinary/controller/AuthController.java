package ec.edu.unl.veterinary.controller;

import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import unl_computation.veterinary.service.AuthService;
import unl_computation.veterinary.service.UsuarioService;
import unl_computation.veterinary.model.Usuario;
import java.io.Serializable;

@Named
@ViewScoped
public class AuthController implements Serializable {

    private String email;
    private String password;
    private String codigoRecuperacion;
    private String nuevaContrasena;

    @Inject
    private AuthService authService;

    @Inject
    private UsuarioService usuarioService;

    public String login() {
        try {
            Usuario usuario = authService.autenticar(email, password);
            if (usuario != null && usuario.isActivo()) {
                // Guardar usuario en sesión
                FacesContext.getCurrentInstance().getExternalContext()
                        .getSessionMap().put("usuario", usuario);

                // Redirección según rol
                if (authService.tieneRol(usuario, "ADMINISTRADOR")) {
                    return "/admin/dashboard.xhtml?faces-redirect=true";
                } else if (authService.tieneRol(usuario, "DIRECTOR")) {
                    return "/director/dashboard.xhtml?faces-redirect=true";
                } else if (authService.tieneRol(usuario, "DOCENTE")) {
                    return "/docente/dashboard.xhtml?faces-redirect=true";
                }
            }

            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Credenciales incorrectas o usuario inactivo",
                            null));
            return null;
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Error en el sistema: " + e.getMessage(),
                            null));
            return null;
        }
    }

    public String logout() {
        FacesContext.getCurrentInstance().getExternalContext()
                .invalidateSession();
        return "/public/login.xhtml?faces-redirect=true";
    }

    public void iniciarRecuperacion() {
        try {
            usuarioService.iniciarRecuperacionContrasena(email);
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_INFO,
                            "Se ha enviado un código a su correo",
                            null));
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Correo no encontrado",
                            null));
        }
    }

    public String restablecerContrasena() {
        try {
            boolean exito = usuarioService.restablecerContrasena(
                    email, codigoRecuperacion, nuevaContrasena);
            if (exito) {
                FacesContext.getCurrentInstance()
                        .addMessage(null, new FacesMessage(
                                FacesMessage.SEVERITY_INFO,
                                "Contraseña actualizada exitosamente",
                                null));
                return "/public/login.xhtml?faces-redirect=true";
            }
        } catch (Exception e) {
            FacesContext.getCurrentInstance()
                    .addMessage(null, new FacesMessage(
                            FacesMessage.SEVERITY_ERROR,
                            "Código inválido o expirado",
                            null));
        }
        return null;
    }

    // Getters y Setters
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getCodigoRecuperacion() { return codigoRecuperacion; }
    public void setCodigoRecuperacion(String codigoRecuperacion) { this.codigoRecuperacion = codigoRecuperacion; }
    public String getNuevaContrasena() { return nuevaContrasena; }
    public void setNuevaContrasena(String nuevaContrasena) { this.nuevaContrasena = nuevaContrasena; }
}