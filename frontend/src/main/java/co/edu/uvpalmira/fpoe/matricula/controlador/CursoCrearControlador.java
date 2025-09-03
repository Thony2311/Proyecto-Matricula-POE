/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;

import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import co.edu.uvpalmira.fpoe.matricula.Cupo;
import co.edu.uvpalmira.fpoe.matricula.Curso;
import co.edu.uvpalmira.fpoe.matricula.Docente;
import co.edu.uvpalmira.fpoe.matricula.Horario;
import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.matricula.Programa;
import co.edu.uvpalmira.fpoe.matricula.logica.IMatricula;
import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.faces.model.SelectItem;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.io.Serializable;
import java.time.DayOfWeek;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.stream.Collectors;

/**
 *
 * @author sarav
 */
@Named
@SessionScoped
public class CursoCrearControlador implements Serializable {

    @Inject
    private IMatricula matricula;
    private Curso curso = new Curso();
    private Asignatura asignatura = new Asignatura();
    private Docente docente = new Docente();
    private Programa programaSeleccionado = new Programa();
    private List<Programa> programas;
    private int grupo;

    /*
    @PostConstruct
    public void init() {
        programas = matricula.findAllPrograma();
        programasConcatenados = new ArrayList<>();
        for (Programa programa : programas) {
            String label = programa.getCodigo() + " - " + programa.getNombre();
            programasConcatenados.add(new SelectItem(programa, label));
        }
    }*/
    @PostConstruct
    public void init() {
        curso = new Curso();
        asignatura = new Asignatura();
        docente = new Docente();
        programaSeleccionado = new Programa();
        programas = matricula.findAllPrograma();
        programasConcatenados = new ArrayList<>();
        for (Programa programa : programas) {
            String label = programa.getCodigo() + " - " + programa.getNombre();
            programasConcatenados.add(new SelectItem(programa, label));
        }
    }

    public int getGrupo() {
        return grupo;
    }

    public void setGrupo(int grupo) {
        this.grupo = grupo;
    }

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public Docente getDocente() {
        return docente;
    }

    public IMatricula getMatricula() {
        return matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public void findAsignatura() {
        try {
            this.asignatura = this.matricula.findAsignaturaByCodigo(this.asignatura.getCodigo());
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "No se encuentra la asignatura con codigo: " + this.asignatura.getCodigo()));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            ex.getMessage()));
            Logger.getLogger(CursoCrearControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void findDocente() {
        try {
            this.docente = this.matricula.findDocenteByNuip(this.docente.getNuip());
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "No se encuentra al docente con codigo: " + this.docente.getNuip()));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            ex.getMessage()));
            Logger.getLogger(CursoCrearControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private LocalTime horaInicio;

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    private LocalTime horaFinal;

    public LocalTime getHoraFinal() {
        return horaFinal;
    }

    public void setHoraFinal(LocalTime horaFinal) {
        this.horaFinal = horaFinal;
    }

    private DayOfWeek diaSeleccionado;

    public void setDiaSeleccionado(DayOfWeek diaSeleccionado) {
        this.diaSeleccionado = diaSeleccionado;
    }

    public List<DayOfWeek> getDiasDeLaSemana() {
        return Arrays.asList(DayOfWeek.values());
    }

    public DayOfWeek getDiaSeleccionado() {
        return diaSeleccionado;
    }

    public void addHorario() {
        // Verifica si ya hay 3 horarios en la lista del curso
        if (this.curso.getHorarios().size() >= 3) {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No puede agregar más de 3 horarios"));
            return; // Termina la ejecución del método
        }

        // Verifica que los datos del nuevo horario no sean nulos
        if (horaInicio != null && horaFinal != null && diaSeleccionado != null) {
            // Crea un nuevo objeto Horario y lo agrega al curso
            Horario horario = new Horario(horaInicio, horaFinal, diaSeleccionado);
            this.curso.addHorario(horario);

            // Resetea los valores de los atributos
            this.horaInicio = null;
            this.horaFinal = null;
            this.diaSeleccionado = null;
        } else {
            // Muestra un mensaje de error si alguno de los datos del horario es nulo
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se ha puesto un horario"));
        }
    }

    private int cantidad = 0;

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public void addCupo() {
        if (programaSeleccionado != null) {
            Cupo cupo = new Cupo(this.cantidad, this.programaSeleccionado);
            this.curso.addCupo(cupo);
            this.programaSeleccionado = null;
            this.cantidad = 0;
        } else {
            FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "No se ha seleccionado un programa"));
        }
    }

    private List<SelectItem> programasConcatenados;

    public List<Programa> getProgramas() {
        return programas;
    }

    public void setProgramas(List<Programa> programas) {
        this.programas = programas;
    }

    public List<SelectItem> getProgramasConcatenados() {
        return programasConcatenados;
    }

    public Programa getProgramaSeleccionado() {
        return programaSeleccionado;
    }

    public void setProgramaSeleccionado(Programa programaSeleccionado) {
        this.programaSeleccionado = programaSeleccionado;
    }

    public void save() {
        try {
            // Obtén el periodo actual
            Periodo periodo = this.matricula.findUltimoPeriodo();

            // Verifica si ya existe un curso con la misma asignatura y grupo
            boolean cursoExiste = this.matricula.existsCursoByAsignaturaAndGrupo(this.asignatura.getCodigo(), this.grupo);

            if (cursoExiste) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Ya existe un curso con la misma asignatura y grupo."));
                return; // Termina la ejecución del método si el curso ya existe
            }

            // Si no existe, procede con el guardado
            System.out.println("Grupo value before saving: " + this.grupo);
            this.curso.setGrupo(this.grupo); // Asigna el valor del grupo
            this.curso.setTotalCupos(this.curso.calcularTotalCupos());
            this.curso.setAsignatura(this.asignatura);
            this.curso.setDocente(this.docente);
            this.curso.setPeriodo(periodo);

            this.matricula.save(this.curso);
            this.curso = new Curso();
            this.grupo = 0;
            this.asignatura = new Asignatura();
            this.docente = new Docente();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("El curso fue guardado con éxito."));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
            Logger.getLogger(Curso.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancel() {
        this.curso = new Curso();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Proceso cancelado"));
    }

}
