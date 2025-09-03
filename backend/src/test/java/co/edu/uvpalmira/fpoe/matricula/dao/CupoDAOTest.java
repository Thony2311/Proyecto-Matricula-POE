/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Cupo;
import co.edu.uvpalmira.fpoe.matricula.Programa;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/**
 *
 * @author Anthony Alzate M
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CupoDAOTest {

    private CupoDAO cupoDAO;
    private ProgramaDAO programaDAO;

    public CupoDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.cupoDAO = new CupoDAO(emf);
        this.programaDAO = new ProgramaDAO(emf);
    }

    @Order(1)
    @Test
    public void testCreate() throws Exception {
        // Crear un programa primero
        Programa programa = new Programa(2724, "TDS");
        programaDAO.create(programa);

        // Crear un cupo asociado al programa
        Cupo cupo = new Cupo(10, programa);
        cupoDAO.create(cupo);

       
        assertEquals(cupo.getCantidad(), 10); // Verificar la cantidad de cupos creada
        assertEquals(cupo.getPrograma().getCodigo(), 2724); // Verificar el código del programa asociado al cupo
    }

}
