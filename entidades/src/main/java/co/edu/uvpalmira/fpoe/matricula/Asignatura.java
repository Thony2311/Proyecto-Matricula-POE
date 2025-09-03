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
 * @author Anthony Alzate Muriel
 */
@Entity
@NamedQueries({
    @NamedQuery(name = "Asignatura.findByCodigo", query = "SELECT a FROM Asignatura AS a WHERE a.codigo = :codigo")
})
public class Asignatura extends AbstractEntity{
    
    @Column(nullable = false, unique = true)
    private String codigo;
    @Column(nullable = false)
    private String nombre;
    @Column(nullable = false)
    private short creditos;
    @Column(nullable = false)
    private short intensidad;

    public Asignatura() {
    }

    public Asignatura(String codigo, String nombre, short creditos, short intensidad) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.intensidad = intensidad;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public short getCreditos() {
        return creditos;
    }

    public void setCreditos(short creditos) {
        this.creditos = creditos;
    }

    public short getIntensidad() {
        return intensidad;
    }

    public void setIntensidad(short intensidad) {
        this.intensidad = intensidad;
    }
    
    
    
}
