package com.example.session08_it210_bai4.custom_validator;

import com.example.session08_it210_bai4.model.dto.UserDto;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PassValidate implements ConstraintValidator<CheckPass, UserDto> {

    @Override
    public boolean isValid(UserDto user, ConstraintValidatorContext context) {
        if (user == null) return true;
        if (user.getPassword() == null && user.getConfirmPassword() == null) return true;
        return user.getPassword() != null && user.getPassword().equals(user.getConfirmPassword());
    }
}