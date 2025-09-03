/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula;

import co.edu.uvpalmira.fpoe.persistence.jpa.entity.AbstractEntity;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import java.time.LocalDateTime;
import java.time.DayOfWeek;
import java.time.LocalTime;

/**
 *
 * @author usuario
 */
@Entity
public class Horario extends AbstractEntity {

    @Column(nullable = false)
    private LocalTime horaInicio;
    @Column(nullable = false)
    private LocalTime horaFinal;
    @Column(nullable = false)
    private DayOfWeek dayWeek;

    public Horario(LocalTime horaInicio, LocalTime horaFinal, DayOfWeek dayWeek) {
        this.horaInicio = horaInicio;
        this.horaFinal = horaFinal;
        this.dayWeek = dayWeek;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public LocalTime getHoraFinal() {
        return horaFinal;
    }

    public DayOfWeek getDayWeek() {
        return dayWeek;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public void setHoraFinal(LocalTime horaFinal) {
        this.horaFinal = horaFinal;
    }

    public void setDayWeek(DayOfWeek dayWeek) {
        this.dayWeek = dayWeek;
    }

    public Horario() {
        this.horaInicio = LocalTime.now();
        this.horaFinal = LocalTime.now();
    }

}
