/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;

import co.edu.uvpalmira.fpoe.matricula.Periodo;
import co.edu.uvpalmira.fpoe.matricula.logica.IMatricula;
import jakarta.enterprise.context.SessionScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import java.io.Serializable;
import java.time.Month;
import java.time.Year;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Anthony Alzate M
 */
@Named
@SessionScoped
public class PeriodoControlador implements Serializable {

    @Inject
    private IMatricula matricula;

    private String mesInicia;
    private String mesFinaliza;
    private int anioInicia;
    private int anioFinaliza;

    public List<Month> getMeses() {
        return Arrays.asList(Month.values());
    }

    public String getMesInicia() {
        return mesInicia;
    }

    public void setMesInicia(String mesInicia) {
        this.mesInicia = mesInicia;
    }

    public String getMesFinaliza() {
        return mesFinaliza;
    }

    public void setMesFinaliza(String mesFinaliza) {
        this.mesFinaliza = mesFinaliza;
    }

    public int getAnioInicia() {
        return anioInicia;
    }

    public void setAnioInicia(int anioInicia) {
        this.anioInicia = anioInicia;
    }

    public int getAnioFinaliza() {
        return anioFinaliza;
    }

    public void setAnioFinaliza(int anioFinaliza) {
        this.anioFinaliza = anioFinaliza;
    }

    private Periodo periodo = new Periodo();

    public Periodo getPeriodo() {
        return periodo;
    }

    public void save() {
        try {
            // Verificar si ya existe un periodo idéntico antes de intentar guardarlo
            if (this.matricula.isPeriodoIdentical(Month.valueOf(mesInicia), Month.valueOf(mesFinaliza),
                    Year.of(anioInicia), Year.of(anioFinaliza))) {
                FacesContext.getCurrentInstance().addMessage(null,
                        new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", "Ya existe un periodo con esas fechas."));
                return; // No guardar y salir del método
            } else {
            }

            // Guardar el periodo si no existe uno idéntico
            this.matricula.save(new Periodo(Month.valueOf(mesInicia), Month.valueOf(mesFinaliza),
                    Year.of(anioInicia), Year.of(anioFinaliza)));
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage("El periodo fue guardado con éxito."));
        } catch (Exception ex) {
            FacesContext.getCurrentInstance().addMessage(null,
                    new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error", ex.getMessage()));
            Logger.getLogger(Periodo.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public void cancel() {
        this.periodo = new Periodo();
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage("Proceso cancelado"));
    }
    
    public List<Periodo> getPeriodos() {
        return this.matricula.findAllPeriodo();
    }
}
