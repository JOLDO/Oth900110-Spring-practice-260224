package com.busanit501.oth900110.controller.exception;

import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.NoHandlerFoundException;

import java.util.Arrays;

@ControllerAdvice   //여러 컨트롤러에 걸쳐 범용적으로 적용되는 기능을 모아놓는 클래스
@Log4j2
public class CommonExceptionAdvice {

    @ResponseBody
    @ExceptionHandler(NumberFormatException.class)
    public String exceptNumber(NumberFormatException numberFormatException) {
        log.error("================숫자 및 문자열 타입 불일치 예외처리 테스트=======================");
        log.error(numberFormatException.getMessage());
        return "Number Format Exception Test!!";
    }

    @ResponseBody
    @ExceptionHandler(Exception.class)
    public  String exceptCommon(Exception exception) {
        log.error("===============어떤 예외가 발생할지 모르니, 범위가 큰 예외로 처리함. 예외처리 테스트=======================");
        log.error(exception.getMessage());

        StringBuffer buffer = new StringBuffer("<ul>");
        buffer.append("<li>" + exception.getMessage() + "</li>");

        Arrays.stream(exception.getStackTrace()).forEach(stackTraceElement -> {
            buffer.append("<li>" + stackTraceElement + "</li>");
        });
        buffer.append("</ul>");
        String result = buffer.toString();
        return result;
    }

    @ExceptionHandler(NoHandlerFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public String notFound() {
        return "/custom404";
    }

}
