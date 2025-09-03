/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package co.edu.uvpalmira.fpoe.matricula.controlador;

import co.edu.uvpalmira.fpoe.matricula.Asignatura;
import co.edu.uvpalmira.fpoe.matricula.Curso;
import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.matricula.logica.IMatricula;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;


/**
 *
 * @author monte
 */
@Named
@SessionScoped
public class ConsultarProgramacionControlador implements Serializable {

    @Inject
    private IMatricula matricula;
    private Long periodoSeleccionado;
    private String codigoAsignatura;
    private List<Curso> resultados;

    public Long getPeriodoSeleccionado() {
        return periodoSeleccionado;
    }

    public String getCodigoAsignatura() {
        return codigoAsignatura;
    }

    public void setCodigoAsignatura(String codigoAsignatura) {
        this.codigoAsignatura = codigoAsignatura;
    }

    public void setPeriodoSeleccionado(Long periodoSeleccionado) {
        this.periodoSeleccionado = periodoSeleccionado;
    }

    public List<Curso> getResultados() {
        return resultados;
    }

    public List<Periodo> getTodosLosPeriodos() {
        return matricula.findAllPeriodo();
    }

    public void buscarPorSemestre() {
        try {
            this.resultados = this.matricula.cursosByPeriodo(this.periodoSeleccionado);
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "No se encuentra el periodo con ID "
                            + this.periodoSeleccionado, null));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", null));
            Logger.getLogger(ConsultarProgramacionControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void buscarPorCodigo() {
        try {
            Asignatura asignatura = this.matricula.findAsignaturaByCodigo(this.getCodigoAsignatura());
            this.resultados = this.matricula.cursosByAsignatura(asignatura.getId());
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "No se encuentra la asignatura con c digo "
                            + this.codigoAsignatura, null));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", null));
            Logger.getLogger(ConsultarProgramacionControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancelar() {
        periodoSeleccionado = null;
        codigoAsignatura = null;
        resultados = null;
    }
}
