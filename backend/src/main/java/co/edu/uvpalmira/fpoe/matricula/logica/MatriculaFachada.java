/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.logica;

import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import co.edu.uvpalmira.fpoe.matricula.Curso;
import co.edu.uvpalmira.fpoe.matricula.Docente;
import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.matricula.Programa;
import co.edu.uvpalmira.fpoe.matricula.dao.AsignaturaDAO;
import co.edu.uvpalmira.fpoe.matricula.dao.CursoDAO;
import co.edu.uvpalmira.fpoe.matricula.dao.DocenteDAO;
import co.edu.uvpalmira.fpoe.matricula.dao.HorarioDAO;
import co.edu.uvpalmira.fpoe.matricula.dao.PeriodoDAO;
import co.edu.uvpalmira.fpoe.matricula.dao.ProgramaDAO;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.PersistenceUnit;
import jakarta.persistence.Query;
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.Month;
import java.time.Year;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 *
 * @author Alzate-Franco-Sinisterra
 */
@ApplicationScoped
public class MatriculaFachada implements IMatricula {

    @PersistenceUnit(name = "FrontendPU")
    private EntityManagerFactory emf;
    private EntityManager entitymanager;
    private AsignaturaDAO asignaturaDAO;
    private DocenteDAO docenteDAO;
    private ProgramaDAO programaDAO;
    private PeriodoDAO periodoDAO;
    private CursoDAO cursoDAO;
    private HorarioDAO horarioDAO;

    public MatriculaFachada() {

    }
    
    @PostConstruct
    public void init() {
        this.asignaturaDAO = new AsignaturaDAO(emf);
        this.docenteDAO = new DocenteDAO(emf);
        this.programaDAO = new ProgramaDAO(emf);
        this.periodoDAO = new PeriodoDAO(emf);
        this.cursoDAO = new CursoDAO(emf);
        this.entitymanager = emf.createEntityManager();
        this.horarioDAO = new HorarioDAO(emf);
    }

    @Override
    public Asignatura findAsignaturaByCodigo(String codigo) {
        return this.asignaturaDAO.findByCodigo(codigo);
    }

    @Override
    public List<Asignatura> findAllAsignatura() {
        return this.asignaturaDAO.findEntities();
    }

    @Override
    public void save(Asignatura asignatura) throws SQLIntegrityConstraintViolationException, Exception {
        this.asignaturaDAO.save(asignatura);
    }

    @Override
    public Docente findDocenteByNuip(Long nuip) {
        return this.docenteDAO.findByNuip(nuip);
    }

    @Override
    public Docente findDocenteByApellido(String apellidos) {
        return this.docenteDAO.findByApellidos(apellidos);
    }

    @Override
    public List<Docente> findAllDocente() {
        return this.docenteDAO.findEntities();
    }

    @Override
    public void save(Docente docente) throws SQLIntegrityConstraintViolationException, Exception {
        this.docenteDAO.save(docente);
    }

    @Override
    public Programa findProgramaByCodigo(long codigo) {
        return this.programaDAO.findByCodigo(codigo);
    }

    @Override
    public List<Programa> findAllPrograma() {
        return this.programaDAO.findEntities();
    }

    @Override
    public void save(Programa programa) throws SQLIntegrityConstraintViolationException, Exception {
        this.programaDAO.save(programa);
    }

    @Override
    public Curso findCurso(long id) {
        return this.cursoDAO.find(id);
    }

    @Override
    public void save(Curso curso) throws SQLIntegrityConstraintViolationException, Exception {
        this.cursoDAO.save(curso);
    }

    @Override
    public Docente findDocenteByNombre(String nombres) {
        return this.docenteDAO.findByNombres(nombres);
    }
    
    @Override
    public void save(Periodo periodo) throws SQLIntegrityConstraintViolationException, Exception {
        this.periodoDAO.save(periodo);
    }

    @Override
    public Periodo findUltimoPeriodo() {
        return this.periodoDAO.findUltimoPeriodo();
    }

    @Override
    public boolean isPeriodoIdentical(Month mesInicia, Month mesFinaliza, Year anioInicia, Year anioFinaliza) {
        return periodoDAO.isPeriodoIdentical(mesInicia, mesFinaliza, anioInicia, anioFinaliza);
    }

    @Override
    public List<Periodo> findAllPeriodo() {
        return this.periodoDAO.findEntities();

    }

    @Override
    public List<Curso> cursosByPeriodo(long id) {
        Periodo periodo = periodoDAO.find(id);
        List<Curso> todosLosCursos = cursoDAO.findEntities();

        List<Curso> cursosDelPeriodo = todosLosCursos.stream()
                .filter(curso -> curso.getPeriodo().getId().equals(periodo.getId()))
                .collect(Collectors.toList());
        return cursosDelPeriodo;
    }

    @Override
    public List<Curso> cursosByAsignatura(long id) {
        Asignatura asignatura = asignaturaDAO.find(id);
        List<Curso> todosLosCursos = cursoDAO.findEntities();

        // Obtiene el último periodo
        Periodo ultimoPeriodo = findUltimoPeriodo();

        List<Curso> cursosDeLaAsignatura = todosLosCursos.stream()
                .filter(curso -> curso.getAsignatura().getId().equals(asignatura.getId()))
                .filter(curso -> curso.getPeriodo().getId().equals(ultimoPeriodo.getId())) // Filtra solo los cursos del último periodo
                .collect(Collectors.toList());
        return cursosDeLaAsignatura;
    }
    
    public boolean existsCursoByAsignaturaAndGrupo(String codigoAsignatura, int grupo) {
        // Realiza la consulta a la base de datos para verificar si existe un curso con la misma asignatura y grupo
        Query query = entitymanager.createQuery("SELECT COUNT(c) FROM Curso c WHERE c.asignatura.codigo = :codigoAsignatura AND c.grupo = :grupo");
        query.setParameter("codigoAsignatura", codigoAsignatura);
        query.setParameter("grupo", grupo);

        Long count = (Long) query.getSingleResult();
        return count > 0;
    }
    
}
