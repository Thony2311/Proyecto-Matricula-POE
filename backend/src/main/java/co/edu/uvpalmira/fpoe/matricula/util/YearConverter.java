/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.uvpalmira.fpoe.matricula.util;

/**
 *
 * @author Anthony Alzate M
 */

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import java.time.Year;

@Converter(autoApply = true)
public class YearConverter implements AttributeConverter<Year, Integer> {

    @Override
    public Integer convertToDatabaseColumn(Year year) {
        return (year != null) ? year.getValue() : null;
    }

    @Override
    public Year convertToEntityAttribute(Integer dbData) {
        return (dbData != null) ? Year.of(dbData) : null;
    }
}
