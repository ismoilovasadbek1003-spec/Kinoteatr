package uz.pdp.movies.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice(basePackages = "uz.pdp.movies")
public class MovieExceptionHandler {

    @ExceptionHandler(MovieNotFoundException.class)
    public String notFound(MovieNotFoundException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURL().toString());
        return "movie/not-found";
    }

}