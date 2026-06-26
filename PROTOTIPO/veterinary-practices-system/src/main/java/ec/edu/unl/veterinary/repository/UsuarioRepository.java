package unl_computation.veterinary.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.TypedQuery;
import unl_computation.veterinary.model.Usuario;
import java.util.List;

public class UsuarioRepository {

    @PersistenceContext(unitName = "veterinaryPU")
    private EntityManager em;

    public Usuario guardar(Usuario usuario) {
        if (usuario.getId() == null) {
            em.persist(usuario);
            return usuario;
        } else {
            return em.merge(usuario);
        }
    }

    public Usuario buscarPorId(Long id) {
        return em.find(Usuario.class, id);
    }

    public Usuario buscarPorEmail(String email) {
        try {
            return em.createNamedQuery("Usuario.findByEmail", Usuario.class)
                    .setParameter("email", email)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    public Usuario buscarPorIdentificacion(String numeroIdentificacion) {
        try {
            return em.createNamedQuery("Usuario.findByIdentificacion", Usuario.class)
                    .setParameter("numero", numeroIdentificacion)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    public List<Usuario> buscarPorApellido(String apellido) {
        return em.createNamedQuery("Usuario.findByApellido", Usuario.class)
                .setParameter("apellido", "%" + apellido + "%")
                .getResultList();
    }

    public List<Usuario> buscarPorRol(String rolNombre) {
        return em.createNamedQuery("Usuario.findByRol", Usuario.class)
                .setParameter("rolNombre", rolNombre)
                .getResultList();
    }

    public List<Usuario> obtenerTodos() {
        return em.createQuery("SELECT u FROM Usuario u ORDER BY u.apellidos, u.nombres", Usuario.class)
                .getResultList();
    }

    public void eliminar(Long id) {
        Usuario usuario = buscarPorId(id);
        if (usuario != null) {
            em.remove(usuario);
        }
    }

    public long contarUsuariosActivos() {
        return em.createQuery("SELECT COUNT(u) FROM Usuario u WHERE u.activo = true", Long.class)
                .getSingleResult();
    }
}