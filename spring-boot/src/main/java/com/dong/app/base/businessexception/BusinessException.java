package com.dong.app.base.businessexception;

public class BusinessException extends RuntimeException{
    private final Integer code;
    private final String message;
    private Object data;

    public BusinessException(Integer code, String message){
        super(message);
        this.code = code;
        this.message = message;
    }

    public BusinessException(Integer code, String message, Object data) {
        super(message);
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public BusinessException(ErrorCode errorCode) {
        this(errorCode.getCode(), errorCode.getMessage());
    }

    public BusinessException(String message) {
        this(500, message);
    }

    public BusinessException(ErrorCode errorCode, Object data) {
        this(errorCode.getCode(), errorCode.getMessage(), data);
    }

    // Getter
    public Integer getCode() {
        return code;
    }

    @Override
    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }

    @Override
    public String toString(){
        if(data != null)return message+data.toString();
        else return message;
    }
}
