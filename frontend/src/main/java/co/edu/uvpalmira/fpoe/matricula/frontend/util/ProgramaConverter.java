/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.frontend.util;

import co.edu.uvpalmira.fpoe.matricula.Programa;
import co.edu.uvpalmira.fpoe.matricula.controlador.CursoCrearControlador;
import jakarta.faces.component.UIComponent;
import jakarta.faces.context.FacesContext;
import jakarta.faces.convert.Converter;
import jakarta.faces.convert.ConverterException;
import jakarta.faces.convert.FacesConverter;

/**
 *
 * @author sarav
 */

@FacesConverter(forClass = Programa.class, value = "programaConverter")
public class ProgramaConverter implements Converter {

    @Override
    public Object getAsObject(FacesContext context, UIComponent component, String value) {
        if (value == null || value.isEmpty()) {
            return null;
        }

        // Aquí debes buscar el Programa por su valor concatenado
        CursoCrearControlador controlador = context.getApplication().evaluateExpressionGet(context, "#{cursoCrearControlador}", CursoCrearControlador.class);
        for (Programa programa : controlador.getProgramas()) {
            if ((programa.getCodigo() + " - " + programa.getNombre()).equals(value)) {
                return programa;
            }
        }
        return null;
    }

    @Override
    public String getAsString(FacesContext context, UIComponent component, Object value) {
        if (value == null) {
            return "";
        }

        if (value instanceof Programa) {
            Programa programa = (Programa) value;
            return programa.getCodigo() + " - " + programa.getNombre();
        } else {
            throw new ConverterException("El valor no es un programa válido: " + value);
        }
    }
}
