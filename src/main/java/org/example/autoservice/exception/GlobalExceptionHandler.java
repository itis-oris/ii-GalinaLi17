package org.example.autoservice.exception;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {


    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgumentException(
            IllegalArgumentException exception,
            HttpServletRequest request,
            Model model
    ) {

        log.warn(
                "Business error on path {}: {}",
                request.getRequestURI(),
                exception.getMessage()

        );


        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());
        model.addAttribute("error", "Некорректный запрос");
        model.addAttribute("message", exception.getMessage());
        model.addAttribute("path", request.getRequestURI());

        return "errors/error";
    }


    @ExceptionHandler(Exception.class)
    public String handleException(
            Exception exception,
            HttpServletRequest request,
            Model model
    ) {

        log.error(
                "Unexpected error on path {}",
                request.getRequestURI(),
                exception
        );
        model.addAttribute("status", HttpStatus.INTERNAL_SERVER_ERROR.value());
        model.addAttribute("error", "Ошибка сервера");
        model.addAttribute("message", "Произошла внутренняя ошибка сервера");
        model.addAttribute("path", request.getRequestURI());

        return "errors/error";


    }
}