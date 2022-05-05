package com.shangc.framwork.result;

public class BizException extends RuntimeException {

    private int code;

    private String message;

    public BizException(){

    }

    public BizException(String message){
        this.message=message;
    }

    public BizException(int code,String message){
        this.code=code;
        this.message=message;
    }

    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
