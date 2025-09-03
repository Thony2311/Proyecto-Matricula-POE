/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.controlador;

import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.FacesConverter;
import java.time.Month;

/**
 *
 * @author Anhtony Alzate Muriel - sacado de la web
 */
@FacesConverter("monthConverter")
public class MonthConverter implements Converter<Month> {

    @Override
    public Month getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }
        return Month.valueOf(value);
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Month value) {
        if (value == null) {
            return "";
        }
        return value.name();
    }
}