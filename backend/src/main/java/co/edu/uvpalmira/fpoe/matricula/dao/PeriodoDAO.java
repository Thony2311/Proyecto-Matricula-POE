/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.NoResultException;
import jakarta.persistence.TypedQuery;
import java.time.Month;
import java.time.Year;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author usuario
 */
public class PeriodoDAO extends AbstractDAO<Periodo> {

    public PeriodoDAO(EntityManagerFactory emf) {
        super(Periodo.class, emf);
    }

    public Periodo findUltimoPeriodo() {
        EntityManager em = getEntityManager();
        try {
            List<Periodo> periodos = em.createNamedQuery("Periodo.findUltimoPeriodo", Periodo.class)
                    .setMaxResults(1)
                    .getResultList();
            if (periodos.isEmpty()) {
                throw new NoResultException("No se encontró el último periodo (No hay periodos registrados)");
            } else {
                return periodos.get(0);
            }
        } finally {
            em.close();
        }
    }

    public boolean isPeriodoIdentical(Month mesInicia, Month mesFinaliza, Year anioInicia, Year anioFinaliza) {
        EntityManager em = getEntityManager(); // Obtener el EntityManager
        try {
            TypedQuery<Periodo> query = em.createNamedQuery("Periodo.findIdenticalPeriodo", Periodo.class);
            query.setParameter("mesInicia", mesInicia);
            query.setParameter("mesFinaliza", mesFinaliza);
            query.setParameter("anioInicia", anioInicia);
            query.setParameter("anioFinaliza", anioFinaliza);

            List<Periodo> result = query.getResultList();
            return !result.isEmpty();
        } finally {
            em.close();
        }
    }

}
