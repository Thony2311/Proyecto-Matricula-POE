/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Docente;
import co.edu.uvpalmira.fpoe.matricula.Genero;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

/**
 *
 * @author Sara Sinisterra Villota (2355303)
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DocenteDAOTest {
    
    private DocenteDAO docenteDAO;
    
     public DocenteDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.docenteDAO = new DocenteDAO(emf);
    }
     
    @Order(1)
    @Test
    public void testCreate() throws Exception {
        Docente docente = new Docente("Biologo",1354390213L, "paco","Martinez",Genero.NO_ESPECIFICADO);
        this.docenteDAO.create(docente);
        assertTrue(true);
    }
    
    @Order(2)
    @Test
    public void testFindByNuip() throws Exception {
        Docente docente = this.docenteDAO.findByNuip(1354390213L);
        assertEquals(docente.getNombres(), "paco");
    }
    
    @Order(3)
    @Test
    public void testUpdate() throws Exception {
        Docente docente = this.docenteDAO.findByNuip(1354390213L);
        docente.setNombres("Paco");
        this.docenteDAO.edit(docente);
        docente = this.docenteDAO.findByNuip(1354390213L);
        assertEquals(docente.getNombres(), "Paco");
    }
    
    @Order(4)
    @Test
    public void testFindByApellidos() throws Exception {
        Docente docente = this.docenteDAO.findByApellidos("Martinez");
        assertEquals(docente.getNombres(), "Paco");
    }
    
}