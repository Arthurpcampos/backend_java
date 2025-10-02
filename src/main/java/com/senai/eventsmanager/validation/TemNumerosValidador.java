package com.senai.eventsmanager.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.val;

public class TemNumerosValidador implements ConstraintValidator<DeveTerNumeros, String>{

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        if(value == null || value.isEmpty()) return false;


        return value.matches(".*\\d.*");
    }

}
