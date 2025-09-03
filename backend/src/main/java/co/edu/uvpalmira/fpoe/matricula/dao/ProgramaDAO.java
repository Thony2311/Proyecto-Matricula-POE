/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;
import co.edu.uvpalmira.fpoe.matricula.Programa;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author usuario
 */
public class ProgramaDAO extends AbstractDAO<Programa> {
    
    public ProgramaDAO(EntityManagerFactory emf) {
        super(Programa.class, emf);
    }
    public Programa findByCodigo(long codigo) {
        EntityManager em = super.getEntityManager();
        return (Programa) em.createNamedQuery("Programa.findByCodigo")
                .setParameter("codigo", codigo).getSingleResult();
    }
    
    
    
}
