package uz.pdp.seances.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import uz.pdp.seances.entity.Seance;

@ControllerAdvice(basePackages = "uz.pdp.movies")
public class SeanceExceptionHandler {

    @ExceptionHandler(SeanceNotFoundException.class)
    public String notFound(SeanceNotFoundException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        model.addAttribute("path", request.getRequestURL().toString());
        return "seance/not-found";
    }

    @ExceptionHandler(SeanceFullException.class)
    public String full(SeanceFullException e, HttpServletRequest request, Model model) {
        model.addAttribute("message", e.getMessage());
        return "seance/full";
    }


}