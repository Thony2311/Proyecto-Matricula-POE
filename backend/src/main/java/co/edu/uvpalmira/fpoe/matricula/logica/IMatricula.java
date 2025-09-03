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
import java.sql.SQLIntegrityConstraintViolationException;
import java.time.Month;
import java.time.Year;
import java.util.List;
import java.util.Optional;

/**
 *
 * @author Alzate-Franco-Sinisterra S
 */
public interface IMatricula {

    public Asignatura findAsignaturaByCodigo(String codigo);

    public List<Asignatura> findAllAsignatura();

    public void save(Asignatura asignatura) throws SQLIntegrityConstraintViolationException, Exception;

    public Docente findDocenteByNuip(Long nuip);

    public Docente findDocenteByApellido(String apellidos);

    public Docente findDocenteByNombre(String nombres);

    public List<Docente> findAllDocente();

    public void save(Docente docente) throws SQLIntegrityConstraintViolationException, Exception;

    public Programa findProgramaByCodigo(long codigo);

    public List<Programa> findAllPrograma();

    public void save(Programa programa) throws SQLIntegrityConstraintViolationException, Exception;

    public Curso findCurso(long id);

    public void save(Curso curso) throws SQLIntegrityConstraintViolationException, Exception;

    public void save(Periodo periodo) throws SQLIntegrityConstraintViolationException, Exception;

    public Periodo findUltimoPeriodo();

    public boolean isPeriodoIdentical(Month mesInicia, Month mesFinaliza, Year anioInicia, Year anioFinaliza);

    public List<Periodo> findAllPeriodo();

    public List<Curso> cursosByPeriodo(long id);

    public List<Curso> cursosByAsignatura(long id);
        
    public boolean existsCursoByAsignaturaAndGrupo(String codigoAsignatura, int grupo);
}
