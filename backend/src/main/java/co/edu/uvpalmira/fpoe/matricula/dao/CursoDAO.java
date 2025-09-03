/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Curso;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author usuario
 */
public class CursoDAO extends AbstractDAO<Curso> {
    
    public CursoDAO(EntityManagerFactory emf) {
        super(Curso.class, emf);
    }
    
}
