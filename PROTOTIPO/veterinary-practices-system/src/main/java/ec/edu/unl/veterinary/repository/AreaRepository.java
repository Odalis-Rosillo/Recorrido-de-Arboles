package ec.edu.unl.veterinary.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import unl_computation.veterinary.model.Area;
import java.util.List;

public class AreaRepository {

    @PersistenceContext(unitName = "veterinaryPU")
    private EntityManager em;

    public Area guardar(Area area) {
        if (area.getId() == null) {
            em.persist(area);
            return area;
        } else {
            return em.merge(area);
        }
    }

    public Area buscarPorId(Long id) {
        return em.find(Area.class, id);
    }

    public Area buscarPorNombre(String nombre) {
        try {
            return em.createNamedQuery("Area.findByNombre", Area.class)
                    .setParameter("nombre", nombre)
                    .getSingleResult();
        } catch (Exception e) {
            return null;
        }
    }

    public List<Area> buscarOperativas() {
        return em.createNamedQuery("Area.findOperativas", Area.class)
                .getResultList();
    }

    public List<Area> buscarPorTermino(String termino) {
        return em.createNamedQuery("Area.searchByNombre", Area.class)
                .setParameter("termino", "%" + termino + "%")
                .getResultList();
    }

    public List<Area> obtenerTodas() {
        return em.createQuery("SELECT a FROM Area a ORDER BY a.nombre", Area.class)
                .getResultList();
    }

    public void eliminar(Long id) {
        Area area = buscarPorId(id);
        if (area != null) {
            em.remove(area);
        }
    }
}