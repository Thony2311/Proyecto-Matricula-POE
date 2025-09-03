/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.frontend.util;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import java.time.DayOfWeek;

/**
 *
 * @author sarav
 */
@FacesConverter("dayOfWeekConverter")
public class DayOfWeekConverter implements Converter<DayOfWeek> {

    @Override
    public DayOfWeek getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return DayOfWeek.valueOf(value);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, DayOfWeek value) {
        if (value == null) {
            return "";
        }
        return value.name();
    }
}
