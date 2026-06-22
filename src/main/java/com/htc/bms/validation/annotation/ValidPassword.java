package com.htc.bms.validation.annotation;


import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.htc.bms.validation.validator.PasswordValidatorC;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy =PasswordValidatorC.class )
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ValidPassword {

	String message() default "password has policy";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };
}
