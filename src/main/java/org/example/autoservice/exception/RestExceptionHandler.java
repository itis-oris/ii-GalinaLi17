package org.example.autoservice.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;


@Slf4j
@RestControllerAdvice(basePackages = "org.example.autoservice.controller.rest")
public class RestExceptionHandler {


    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)

    public ApiErrorResponse handleIllegalArgumentException(
            IllegalArgumentException exception,
            HttpServletRequest request
    ) {

        log.warn(
                "REST business error on path {}: {}",
                request.getRequestURI(),
                exception.getMessage()
        );


        return new ApiErrorResponse(
                LocalDateTime.now(),
                HttpStatus.BAD_REQUEST.value(),
                "Bad Request",

                exception.getMessage(),
                request.getRequestURI()
        );
    }



    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public ApiErrorResponse handleException(
            Exception exception,
            HttpServletRequest request
    ) {
        log.error(
                "REST unexpected error on path {}",
                request.getRequestURI(),
                exception
        );


        return new ApiErrorResponse(
                LocalDateTime.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal Server Error",
                "Произошла внутренняя ошибка сервера",
                request.getRequestURI()
        );

    }
}