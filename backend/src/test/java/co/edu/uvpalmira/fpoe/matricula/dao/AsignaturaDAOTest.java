/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

/**
 *
 * @author Sara Sinisterra Villota
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class AsignaturaDAOTest {
    
    private AsignaturaDAO asignaturaDAO;
    
     public AsignaturaDAOTest (){
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.asignaturaDAO = new AsignaturaDAO(emf);
    }
     
    @Order(1)
    @Test
    public void testCreate() throws Exception {
        
        Asignatura asignatura = new Asignatura("362941Q","Algebra linal",(short)2,(short)6);
        this.asignaturaDAO.create(asignatura);
        assertTrue(true);
    }
    
    @Order(2)
    @Test
    public void testFind() throws Exception {
        Asignatura asignatura = this.asignaturaDAO.findByCodigo("362941Q");
        assertEquals(asignatura.getNombre(), "Algebra linal");
    }
    
    @Order(3)
    @Test
    public void testUpdate() throws Exception {
        Asignatura asignatura = this.asignaturaDAO.findByCodigo("362941Q");
        asignatura.setNombre("Algebra Lineal");
        this.asignaturaDAO.edit(asignatura);
        asignatura = this.asignaturaDAO.findByCodigo("362941Q");
        assertEquals(asignatura.getNombre(), "Algebra Lineal");
    }
    
}
