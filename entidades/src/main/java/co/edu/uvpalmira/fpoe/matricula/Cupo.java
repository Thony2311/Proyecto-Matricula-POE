/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula;

import co.edu.uvpalmira.fpoe.persistence.jpa.entity.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.OneToOne;

/**
 *
 * @author Anthony Alzate M
 */
@Entity
public class Cupo extends AbstractEntity {

    // Atributos propios
    @Column(nullable = false)
    private int cantidad;
    @Column(nullable = false)
    public int disponibles;

    // Implementacion de relaciones
    @OneToOne
    private Programa programa; //Relacion 1 a 1 con Programa

    public Cupo() {
    }

    public Cupo(int cantidad, Programa programa) {
        this.cantidad = cantidad;
        this.programa = programa;
        this.disponibles = calcularDisponibles();
    }

    private int calcularDisponibles() {
        int total = 0;
        // Logica 
        return total;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Programa getPrograma() {
        return programa;
    }

    public void setPrograma(Programa programa) {
        this.programa = programa;
    }
    
    public String getProgramaConcatenado() {
        return programa.getCodigo() + " - " + programa.getNombre();
    }


}
