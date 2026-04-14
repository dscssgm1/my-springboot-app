package com.dong.app.base.validator;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.List;

@Aspect
@Component
public class Validators {
    @Autowired
    List<Validator> validators;
	
	@Before("execution(public * com.dong.app.base.service.UserService.*(..)) && args(email, password, name)")
	@Order(1)
    public void sign_up_validate(String email, String password, String name) {
		for (Validator validator : this.validators) {
			validator.validate(email, password, name);
		}
    }
	
	@Before("execution(public * com.dong.app.base.service.UserService.*(..)) && args(email, password)")
	public void log_in_validate(String email, String password) {
		String name = "Dawn";
		this.sign_up_validate(email, password, name);
    }
}