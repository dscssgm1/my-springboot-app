package com.dong.app.base.datatemplates;

public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private long timestamp;

    public ApiResponse(){
        this.timestamp = System.currentTimeMillis();
    }

    public static <T> ApiResponse<T> success(T data){
        ApiResponse<T> responce = new ApiResponse<>();
        responce.setSuccess(true);
        responce.setMessage("操作成功");
        responce.setData(data);
        return responce;
    }

    public static <T> ApiResponse<T> success(T data, String message){
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(true);
        response.setData(data);
        response.setMessage(message);
        return response;
    }

    public static<T> ApiResponse<T> error(String message){
        ApiResponse<T> response = new ApiResponse<>();
        response.setSuccess(false);
        response.setMessage(message);
        return response;
    }

    public void setData(T data) {
        this.data = data;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getMessage() {
        return message;
    }

    public boolean isSuccess() {
        return success;
    }
}
