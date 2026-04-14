package com.dong.app.base.businessexception;

public enum ErrorCode {
    SUCCESS(200, "成功"),
    PARAMS_ERROR(400, "请求参数错误"),
    UNAUTHORIZED(401, "未登录"),
    FORBIDDEN(403, "无权限"),
    NOT_FOUND(404, "请求数据不存在"),
    SYSTEM_ERROR(500, "系统内部异常"),
    USER_NOT_FOUND(1002, "用户不存在"),
    EMAIL_EXISTS(1003, "邮箱已注册"),
    PASSWORD_ERROR(1005, "密码错误"),
    DATA_INVALID(1006, "无效数据");



    private final Integer code;
    private final String message;

    ErrorCode(Integer code, String message) {
        this.code = code;
        this.message = message;
    }

    // 必须添加getter方法
    public Integer getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
