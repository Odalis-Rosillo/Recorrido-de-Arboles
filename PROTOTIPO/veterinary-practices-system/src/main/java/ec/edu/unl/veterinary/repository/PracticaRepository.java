package unl_computation.veterinary.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import unl_computation.veterinary.model.Practica;
import unl_computation.veterinary.model.EstadoPractica;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class PracticaRepository {

    @PersistenceContext(unitName = "veterinaryPU")
    private EntityManager em;

    public Practica guardar(Practica practica) {
        if (practica.getId() == null) {
            em.persist(practica);
            return practica;
        } else {
            return em.merge(practica);
        }
    }

    public Practica buscarPorId(Long id) {
        return em.find(Practica.class, id);
    }

    public List<Practica> buscarPorEstado(EstadoPractica estado) {
        return em.createNamedQuery("Practica.findByEstado", Practica.class)
                .setParameter("estado", estado)
                .getResultList();
    }

    public List<Practica> buscarPorDocente(Long docenteId) {
        return em.createNamedQuery("Practica.findByDocente", Practica.class)
                .setParameter("docenteId", docenteId)
                .getResultList();
    }

    public List<Practica> buscarPorFechaRango(LocalDate inicio, LocalDate fin) {
        return em.createNamedQuery("Practica.findByFechaRange", Practica.class)
                .setParameter("start", inicio)
                .setParameter("end", fin)
                .getResultList();
    }

    public List<Practica> buscarConflictos(Long areaId, LocalDate fecha,
                                           LocalTime horaInicio, LocalTime horaFin,
                                           Long practicaId) {
        return em.createNamedQuery("Practica.findConflictos", Practica.class)
                .setParameter("areaId", areaId)
                .setParameter("fecha", fecha)
                .setParameter("horaInicio", horaInicio)
                .setParameter("horaFin", horaFin)
                .setParameter("practicaId", practicaId != null ? practicaId : -1L)
                .getResultList();
    }

    public List<Practica> buscarAprobadasPorFecha(LocalDate fecha) {
        return em.createNamedQuery("Practica.findAprobadasPorFecha", Practica.class)
                .setParameter("fecha", fecha)
                .getResultList();
    }

    public List<Object[]> obtenerReportePracticas(LocalDate inicio, LocalDate fin,
                                                  Long docenteId, Long areaId) {
        StringBuilder jpql = new StringBuilder(
                "SELECT p.area.nombre, p.asignatura, p.ciclo, " +
                        "CONCAT(p.docente.nombres, ' ', p.docente.apellidos), " +
                        "p.fecha, STRING_AGG(t, ', ') " +
                        "FROM Practica p, IN(p.temas) t " +
                        "WHERE p.fecha BETWEEN :inicio AND :fin " +
                        "AND p.estado IN ('APROBADA', 'FINALIZADA') "
        );

        if (docenteId != null) {
            jpql.append("AND p.docente.id = :docenteId ");
        }
        if (areaId != null) {
            jpql.append("AND p.area.id = :areaId ");
        }

        jpql.append("GROUP BY p.area.nombre, p.asignatura, p.ciclo, p.docente.nombres, p.docente.apellidos, p.fecha");

        var query = em.createQuery(jpql.toString(), Object[].class)
                .setParameter("inicio", inicio)
                .setParameter("fin", fin);

        if (docenteId != null) {
            query.setParameter("docenteId", docenteId);
        }
        if (areaId != null) {
            query.setParameter("areaId", areaId);
        }

        return query.getResultList();
    }

    public void eliminar(Long id) {
        Practica practica = buscarPorId(id);
        if (practica != null) {
            em.remove(practica);
        }
    }
}