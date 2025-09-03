/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Horario;
import co.edu.uvpalmira.fpoe.persistence.jpa.dao.AbstractDAO;
import jakarta.persistence.EntityManagerFactory;

/**
 *
 * @author Anthony Alzate M
 */
public class HorarioDAO extends AbstractDAO<Horario> {

    public HorarioDAO(EntityManagerFactory emf) {
        super(Horario.class, emf);
    }
    
    
}
