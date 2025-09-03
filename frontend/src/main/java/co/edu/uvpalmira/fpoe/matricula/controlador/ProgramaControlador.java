/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;


import co.edu.uvpalmira.fpoe.matricula.Programa;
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
 * @author Anthony Alzate M
 */
@Named
@SessionScoped
public class ProgramaControlador implements Serializable{

    @Inject
    private IMatricula matricula;

    private Programa programa = new Programa();

    public Programa getPrograma() {
        return programa;
    }



    public void save() {
        try {
            this.matricula.save(this.programa);
            this.programa = new Programa();
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("El programa fue guardado con exito."));
        }catch(java.sql.SQLIntegrityConstraintViolationException ex){
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "El programa ya se encuentra registrado: " + this.programa.getCodigo()));
        }catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
            Logger.getLogger(Programa.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancel() {
        this.programa = new Programa();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Proceso cancelado"));
    }

    public void search() {
        try {
            this.programa = this.matricula.findProgramaByCodigo(programa.getCodigo());
        } catch (jakarta.persistence.NoResultException ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
                            "No se encuentra un programa con codigo: " + this.programa.getCodigo()));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error",
                            ex.getMessage()));
            Logger.getLogger(ProgramaControlador.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    /*
    public List<Programa> getProgramas() {
        return this.matricula.findAllProgramas();
    }
    */
}
