package com.example.session08_it210_bai4.custom_validator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ElementType.TYPE})
@Retention(RUNTIME)
@Constraint(validatedBy = {PassValidate.class})
@Documented
public @interface CheckPass {
    String message() default "Mật khẩu xác nhận không khớp!";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}