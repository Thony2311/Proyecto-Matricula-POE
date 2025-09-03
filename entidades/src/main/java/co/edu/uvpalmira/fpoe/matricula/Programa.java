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

/**
 *
 * @author USER010
 */
@Entity
@NamedQueries({
    @NamedQuery(name= "Programa.findByCodigo",
            query="SELECT p FROM Programa AS p WHERE p.codigo = :codigo")
})
public class Programa extends AbstractEntity {
    
    @Column(nullable=false, unique=true)
    private long codigo;
    @Column(nullable=false, unique=true)
    private String nombre;

    public Programa() {
    }

    public Programa(long codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public long getCodigo() {
        return this.codigo;
    }

    public void setCodigo(long codigo) {
        this.codigo = codigo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
    
}
