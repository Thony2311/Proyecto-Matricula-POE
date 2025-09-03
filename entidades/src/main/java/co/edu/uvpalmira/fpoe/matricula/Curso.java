/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula;

import co.edu.uvpalmira.fpoe.persistence.jpa.entity.AbstractEntity;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author Anthony Alzate M
 */
@Entity
public class Curso extends AbstractEntity {

    // Atributos propios
    @Column(unique = true, nullable = false)
    private int grupo;

    // Implementacion de relaciones
    // Relaciones 1 a 1
    @OneToOne(optional = false)
    private Asignatura asignatura;
    @OneToOne(optional = true)
    private Docente docente;
    @OneToOne(optional = false)
    private Periodo periodo;

    // Relaciones a muchos
    @ManyToMany(cascade = CascadeType.ALL)
    private List<Horario> horarios = new LinkedList<>();
    @OneToMany(cascade = CascadeType.ALL)
    private List<Cupo> cupos = new LinkedList<>();

    // Atributo derivado o calculado
    @Column(nullable = false)
    private int totalCupos;

    public Curso() {
    }

    public Curso(int grupo, Asignatura asignatura, Docente docente, Periodo periodo) {
        this.grupo = grupo;
        this.asignatura = asignatura;
        this.docente = docente;
        this.periodo = periodo;
        this.totalCupos = calcularTotalCupos();
    }

    public int calcularTotalCupos() {
        int total = 0;
        for (Cupo cupo : cupos) {
            total += cupo.getCantidad();
        }
        return total;
    }

    public void setTotalCupos(int totalCupos) {
        this.totalCupos = totalCupos;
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

    public void setAsignatura(Asignatura asignatura) {
        this.asignatura = asignatura;
    }

    public Docente getDocente() {
        return docente;
    }

    public void setDocente(Docente docente) {
        this.docente = docente;
    }

    public Periodo getPeriodo() {
        return periodo;
    }

    public void setPeriodo(Periodo periodo) {
        this.periodo = periodo;
    }

    public List<Horario> getHorarios() {
        return horarios;
    }

    public void setHorarios(List<Horario> horarios) {
        this.horarios = horarios;
    }

    public List<Cupo> getCupos() {
        return cupos;
    }

    public void setCupos(List<Cupo> cupos) {
        this.cupos = cupos;
        this.totalCupos = calcularTotalCupos();
    }

    public int getTotalCupos() {
        return totalCupos;
    }

    // Metodo para agregar un nuevo horario
    public void addHorario(Horario horario) {
        this.horarios.add(horario);
    }

    // Metodo para eliminar un horario
    public void removeHorario(Horario horario) {
        this.horarios.remove(horario);
    }

    // Metodo para agregar un nuevo cupo
    public void addCupo(Cupo cupo) {
        this.cupos.add(cupo);
        this.totalCupos = calcularTotalCupos();
    }

    // Metodo para eliminar un cupo
    public void removeCupo(Cupo cupo) {
        this.cupos.remove(cupo);
        this.totalCupos = calcularTotalCupos();
    }

}
