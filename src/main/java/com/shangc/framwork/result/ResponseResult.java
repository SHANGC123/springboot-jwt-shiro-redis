package com.shangc.framwork.result;


/**
 * Create by jinhaishan on 18/6/14
 **/
public class ResponseResult {

    private Integer code;

    private boolean success;

    private String message;

    private Object data;

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Object getData() {
        return data;
    }

    public void setData(Object data) {
        this.data = data;
    }

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public ResponseResult() {
    }

    public ResponseResult(boolean success, String message, Object data, Integer code) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.code = code;
    }

    public ResponseResult(boolean success, Object data, Integer code) {
        this.success = success;
        this.data = data;
        this.code = code;
    }

    public ResponseResult(boolean success, Integer code, String message) {
        this.success = success;
        this.message = message;
        this.code = code;
    }

}
