/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Horario;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.DayOfWeek;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/**
 *
 * @author USER010
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class HorarioDAOTest {

    private HorarioDAO horarioDAO;

    public HorarioDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.horarioDAO = new HorarioDAO(emf);
    }

    @Order(1)
    @Test
    public void testCreate() throws Exception {
        // Crear un horario para probar
        Horario horario = new Horario(LocalTime.of(8, 0), LocalTime.of(12, 0), DayOfWeek.MONDAY);
        horarioDAO.create(horario);

        // Verificar que se haya asignado un ID válido después de la creación
        assertNotNull(horario.getId());
    }

}
