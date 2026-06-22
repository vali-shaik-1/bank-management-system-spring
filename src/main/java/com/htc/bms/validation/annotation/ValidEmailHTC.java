package com.htc.bms.validation.annotation;


import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import com.htc.bms.validation.validator.HTCEmailValidator;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = HTCEmailValidator.class)
@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
public @interface ValidEmailHTC {
	String message() default  "Only HTC company email addresses are allowed";
	
	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };
	
}
