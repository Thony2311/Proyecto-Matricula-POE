/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;

import co.edu.uvpalmira.fpoe.matricula.Asignatura;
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
 * @author Sarav
 */
@Named
@SessionScoped
public class AsignaturaControlador implements Serializable{

    @Inject
    private IMatricula matricula;

    private Asignatura asignatura = new Asignatura();

    public Asignatura getAsignatura() {
        return asignatura;
    }

    public void save() {
        try {
            this.matricula.save(this.asignatura);
            this.asignatura = new Asignatura();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("La asignatura fue guardada con exito."));
        } catch (java.sql.SQLIntegrityConstraintViolationException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "La asignatura ya se encuentra registrado: " + this.asignatura.getCodigo()));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
            Logger.getLogger(Asignatura.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancel() {
        this.asignatura = new Asignatura();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Proceso cancelado"));
    }

    public void search() {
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
            Logger.getLogger(AsignaturaControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Asignatura> getAsignaturas() {
        return this.matricula.findAllAsignatura();
    }
}
