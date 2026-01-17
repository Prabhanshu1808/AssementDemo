package com.employee.demo.Dto;


public class ResponseData {

    private Object data;
    private boolean status;
    private String message;

    public ResponseData() {}

    public ResponseData(Object data, boolean status, String message) {
        this.data = data;
        this.status = status;
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public boolean isStatus() {
        return status;
    }

    public String getMessage() {
        return message;
    }
}
