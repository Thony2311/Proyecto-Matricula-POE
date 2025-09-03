/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Periodo;
import jakarta.persistence.EntityManagerFactory;
import java.time.Month;
import java.time.Year;
import jakarta.persistence.Persistence;
import java.util.List;
import java.util.Optional;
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
public class PeriodoDAOTest {

    private PeriodoDAO periodoDAO;

    public PeriodoDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.periodoDAO = new PeriodoDAO(emf);
    }

    @Order(1)
    @Test
    public void testCreate() throws Exception {
        Periodo periodo = new Periodo(Month.FEBRUARY, Month.JULY, Year.now(), Year.of(2024));
        this.periodoDAO.create(periodo);

        Periodo periodo1 = new Periodo(Month.valueOf("AUGUST"), Month.DECEMBER, Year.of(2025), Year.of(2025));
        this.periodoDAO.create(periodo1);
        assertTrue(true);
    }

    @Order(2)
    @Test
    public void testFind() throws Exception {
        Periodo tperiodo = this.periodoDAO.find(1L);
        assertEquals(tperiodo.getMesInicia(), Month.FEBRUARY);
    }

    @Order(3)
    @Test

    public void testUltimoPeriodo() throws Exception {
        Periodo ultimoPeriodo = periodoDAO.findUltimoPeriodo();
        assertEquals(ultimoPeriodo.getMesInicia(), Month.valueOf("AUGUST"));
        // Verificar que se haya encontrado un periodo

    }

    @Order(4)
    @Test
    public void testIsPeriodoIdentical_False() {
        boolean result = periodoDAO.isPeriodoIdentical(Month.FEBRUARY, Month.JUNE, Year.of(2024), Year.of(2024));
        assertFalse(result);
    }

}
