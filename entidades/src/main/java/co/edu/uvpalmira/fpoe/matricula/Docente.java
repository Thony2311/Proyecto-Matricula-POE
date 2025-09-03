/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;

/**
 *
 * @author Sara Sinisterra Villota
 */
@Entity
@NamedQueries({
    @NamedQuery(name = "Docente.findByNuip", query = "SELECT d FROM Docente AS d WHERE d.nuip = :nuip"),
    @NamedQuery(name = "Docente.findByApellidos", query = "SELECT d FROM Docente AS d WHERE d.apellidos = :apellidos"),
    @NamedQuery(name = "Docente.findByNombres", query = "SELECT d FROM Docente AS d WHERE d.nombres = :nombres")
})
public class Docente extends Persona {

    @Column(nullable = false)
    private String profesion;

    public Docente() {
    }

    public Docente(String profesion, Long nuip, String nombres, String apellidos, Genero genero) {
        //Llamado a la superclase
        super(nuip, nombres, apellidos, genero);
        this.profesion = profesion;
    }

    public String getProfesion() {
        return profesion;
    }

    public void setProfesion(String profesion) {
        this.profesion = profesion;
    }

}
