/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Programa;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.TestMethodOrder;

/**
 *
 * @author usuario
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ProgramaDAOTest {

    private ProgramaDAO programaDAO;

    public ProgramaDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.programaDAO = new ProgramaDAO(emf);
    }

    @Order(1)
    @Test
    public void testCreate() throws Exception {
        Programa programa = new Programa(2724, "TDS");
        this.programaDAO.create(programa);
        assertTrue(true);
    }
    
    @Order(2)
    @Test
    public void testFindByCodigo() throws Exception {
        Programa programa = this.programaDAO.findByCodigo(2724);
        assertEquals(programa.getNombre(), "TDS");
    }
    
}
