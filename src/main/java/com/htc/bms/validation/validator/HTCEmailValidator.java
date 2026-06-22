package com.htc.bms.validation.validator;

import com.htc.bms.validation.annotation.ValidEmailHTC;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class HTCEmailValidator implements ConstraintValidator<ValidEmailHTC, String> {

	@Override
	public boolean isValid(String email, ConstraintValidatorContext context) {
		if (email == null)
			return false;
		 return email.toLowerCase().endsWith("@htcinc.com");
		 
//		return email.toLowerCase().matches("^[A-Za-z0-9._%+-]+@htcinc\\.com$");
	}

}
