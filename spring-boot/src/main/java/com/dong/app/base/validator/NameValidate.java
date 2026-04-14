package com.dong.app.base.validator;

import com.dong.app.base.businessexception.BusinessException;
import com.dong.app.base.businessexception.ErrorCode;
import org.springframework.stereotype.Component;

@Component
public class NameValidate implements Validator{
	public void validate(String email, String password, String name) {
        if (name == null || name.isEmpty() || name.length() > 20) {
            throw new BusinessException(ErrorCode.DATA_INVALID, name);
        }
    }
}