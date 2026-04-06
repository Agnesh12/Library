package com.example.LibraryManagement.API.Response;

public class ApiResponse<T> {
    private T Data;
    private String Message;
    private boolean isSuccess;
    public T getData() {
        return Data;
    }

    public void SetData(T data) {
        this.Data = data;
    }
    public String getMessage() {
        return Message;
    }
    public void SetMessage(String message) {
        this.Message = message;
    }
    public boolean isSuccess() {
        return isSuccess;
    }
    public void setSuccess(boolean isSuccess) {
        this.isSuccess = isSuccess;
    }
    public ApiResponse(T data,String message, boolean isSuccess) {
        this.Data = data;
        this.Message = message;
        this.isSuccess = isSuccess;
    }
}
