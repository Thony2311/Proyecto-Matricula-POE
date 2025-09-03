/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.dao;

import co.edu.uvpalmira.fpoe.matricula.Cupo;
import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import co.edu.uvpalmira.fpoe.matricula.Docente;
import co.edu.uvpalmira.fpoe.matricula.Curso;
import co.edu.uvpalmira.fpoe.matricula.Genero;
import co.edu.uvpalmira.fpoe.matricula.Horario;
import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.matricula.Programa;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.time.Month;
import java.time.Year;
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
public class CursoDAOTest {

    private CursoDAO cursoDAO;
    private ProgramaDAO programaDAO;
    private DocenteDAO docenteDAO;
    private CupoDAO cupoDAO;
    private AsignaturaDAO asignaturaDAO;
    private HorarioDAO horarioDAO;
    private PeriodoDAO periodoDAO;

    public CursoDAOTest() {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("MatriculaPU");
        this.cursoDAO = new CursoDAO(emf);
        this.programaDAO = new ProgramaDAO(emf);
        this.docenteDAO = new DocenteDAO(emf);
        this.cupoDAO = new CupoDAO(emf);
        this.asignaturaDAO = new AsignaturaDAO(emf);
        this.horarioDAO = new HorarioDAO(emf);
        this.periodoDAO = new PeriodoDAO(emf);

    }

    @Order(1)
    @Test
    public void testCreate() throws Exception {

        // Crear un programa primero
        Programa programa = new Programa(2724, "TDS");
        programaDAO.create(programa);

        Programa programa1 = new Programa(2879, "Ing Ind");
        programaDAO.create(programa1);

        // Crear un cupo asociado al programa
        Cupo cupo = new Cupo(10, programa);
        cupoDAO.create(cupo);

        Cupo cupo1 = new Cupo(20, programa1);
        cupoDAO.create(cupo1);

        //Crear un Docente
        Docente docente = new Docente("Biologo", 1354390213L, "paco", "Martinez", Genero.NO_ESPECIFICADO);
        this.docenteDAO.create(docente);

        //Crear una asignatura
        Asignatura asignatura = new Asignatura("362941Q", "Algebra linal", (short) 2, (short) 6);
        this.asignaturaDAO.create(asignatura);

        //Crear Horario
        Horario horario = new Horario(LocalTime.of(8, 0), LocalTime.of(12, 0), DayOfWeek.MONDAY);
        horarioDAO.create(horario);

        Horario horario1 = new Horario(LocalTime.of(10, 0), LocalTime.of(12, 0), DayOfWeek.WEDNESDAY);
        horarioDAO.create(horario1);

        //Crear dos periodos
        Periodo periodo = new Periodo(Month.FEBRUARY, Month.JULY, Year.now(), Year.of(2024));
        this.periodoDAO.create(periodo);

        Periodo periodo1 = new Periodo(Month.AUGUST, Month.DECEMBER, Year.of(2025), Year.of(2025));
        this.periodoDAO.create(periodo1);
        assertTrue(true);

        // Por ultimo crear CURSO
        Curso curso = new Curso(51, asignatura, docente, periodoDAO.findUltimoPeriodo());
        curso.addCupo(cupo);
        curso.addCupo(cupo1);
        curso.addHorario(horario);
        curso.addHorario(horario1);
        cursoDAO.create(curso);
        
        assertEquals(curso.getTotalCupos(), 30);
    }
}
