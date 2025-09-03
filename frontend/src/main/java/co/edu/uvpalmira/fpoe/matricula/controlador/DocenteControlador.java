/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;

import co.edu.uvpalmira.fpoe.matricula.Docente;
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
 * @author sarav
 */
@Named
@SessionScoped
public class DocenteControlador implements Serializable{

    @Inject
    private IMatricula matricula;

    private Docente docente = new Docente();

    public Docente getDocente() {
        return docente;
    }

    public void save() {
        try {
            this.matricula.save(this.docente);
            this.docente = new Docente();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("El docente fue guardado con exito."));
        }catch(java.sql.SQLIntegrityConstraintViolationException ex){
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "El docente ya se encuentra registrado: " + this.docente.getNuip()));
        }catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
            Logger.getLogger(Docente.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancel() {
        this.docente = new Docente();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Proceso cancelado"));
    }

    public void search() {
        try {
            this.docente = this.matricula.findDocenteByNuip(this.docente.getNuip());
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "No se encuentra el docente con codigo: " + this.docente.getNuip()));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            ex.getMessage()));
            Logger.getLogger(DocenteControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public List<Docente> getDocentes() {
        return this.matricula.findAllDocente();
    }
}
