/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Docente;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author Sara Sinisterra Villota (2355303)
 */
public class DocenteDAO extends AbstractDAO<Docente> {

    public DocenteDAO(EntityManagerFactory emf) {
        super(Docente.class, emf);
    }

    public Docente findByNuip(Long nuip) {
        EntityManager em = super.getEntityManager();
        return (Docente) em.createNamedQuery("Docente.findByNuip").setParameter("nuip", nuip).getSingleResult();
    }
    
    public Docente findByApellidos(String apellidos) {
        EntityManager em = super.getEntityManager();
        return (Docente) em.createNamedQuery("Docente.findByApellidos").setParameter("apellidos", apellidos).getSingleResult();
    }
    
    public Docente findByNombres(String nombres) {
        EntityManager em = super.getEntityManager();
        return (Docente) em.createNamedQuery("Docente.findByNombres").setParameter("nombres", nombres).getSingleResult();
    }
}
