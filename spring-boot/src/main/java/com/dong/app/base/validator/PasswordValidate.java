package com.dong.app.base.validator;

import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class PasswordValidate implements Validator{
	public void validate(String email, String password, String name) {
        if (!password.matches("^.{6,20}$")) {
            throw new BusinessException(ErrorCode.DATA_INVALID, password);
        }
    }
}