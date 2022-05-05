package com.shangc.framwork.result;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;


@ControllerAdvice
public class ApiExceptionHandler {

    private Logger logger = LoggerFactory.getLogger(ApiExceptionHandler.class);

    @ExceptionHandler
    @ResponseBody
    public ResponseResult bizExceptionHandler(HttpServletRequest request, BizException e) {
        logger.error(e.getMessage(), e);
        logger.info("走的是这个bizExceptionHandler");
        return new ResponseResult(false, 504, e.getMessage());

    }


    @ExceptionHandler
    @ResponseBody
    public ResponseResult runTimeExceptionHandler(HttpServletRequest request, RuntimeException exception) {
        logger.error(exception.getMessage(), exception);
        logger.info("走的是这个bizExceptionHandler");
        return new ResponseResult(false, 504, exception.getMessage());

    }



    @ExceptionHandler
    @ResponseBody
    public ResponseResult exceptionHandler(HttpServletRequest request, Exception exception) {
        logger.error(exception.getMessage(), exception);
        logger.info("走的是这个exceptionHandler");
        return new ResponseResult(false, 400, exception.getMessage());
    }
}
