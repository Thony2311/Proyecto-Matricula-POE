/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;
import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author sarav
 */
public class AsignaturaDAO extends AbstractDAO<Asignatura> {

    public AsignaturaDAO(EntityManagerFactory emf) {
        super(Asignatura.class, emf);
    }

    public Asignatura findByCodigo(String codigo) {
        EntityManager em = super.getEntityManager();
        return (Asignatura) em.createNamedQuery("Asignatura.findByCodigo").setParameter("codigo", codigo).getSingleResult();
    }

}
