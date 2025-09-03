/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula;

import co.edu.uvpalmira.fpoe.persistence.jpa.entity.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import java.time.Month;
import java.time.Year;

/**
 *
 * @author usuario
 */
@Entity
@NamedQueries({
    @NamedQuery(name = "Periodo.findUltimoPeriodo", query = "SELECT p FROM Periodo p ORDER BY p.id DESC"),
    @NamedQuery(name = "Periodo.findIdenticalPeriodo", query = "SELECT p FROM Periodo p WHERE p.mesInicia = :mesInicia AND p.mesFinaliza = :mesFinaliza AND p.anioInicia = :anioInicia AND p.anioFinaliza = :anioFinaliza")
})
public class Periodo extends AbstractEntity {

    @Column(nullable = false)
    private Month mesInicia;

    @Column(nullable = false)
    private Month mesFinaliza;

    @Column(nullable = false)
    private Year anioInicia;

    @Column(nullable = false)
    private Year anioFinaliza;

    public Periodo(Month mesInicia, Month mesFinaliza, Year anioInicia, Year anioFinaliza) {
        this.mesInicia = mesInicia;
        this.mesFinaliza = mesFinaliza;
        this.anioInicia = anioInicia;
        this.anioFinaliza = anioFinaliza;
    }

    public Periodo() {
    }

    public Month getMesInicia() {
        return mesInicia;
    }

    public void setMesInicia(Month mesInicia) {
        this.mesInicia = mesInicia;
    }

    public Month getMesFinaliza() {
        return mesFinaliza;
    }

    public void setMesFinaliza(Month mesFinaliza) {
        this.mesFinaliza = mesFinaliza;
    }

    public Year getAnioInicia() {
        return anioInicia;
    }

    public void setAnioInicia(Year anioInicia) {
        this.anioInicia = anioInicia;
    }

    public Year getAnioFinaliza() {
        return anioFinaliza;
    }

    public void setAnioFinaliza(Year anioFinaliza) {
        this.anioFinaliza = anioFinaliza;
    }

    @Override
    public Long getId() {
        return id;
    }

    @Override
    public void setId(Long id) {
        this.id = id;
    }


    @Override
    public String toString() {
        return "inicia: " + mesInicia + " - " + anioInicia + " | finaliza: " + mesFinaliza + " - " + anioFinaliza;
    }

}
