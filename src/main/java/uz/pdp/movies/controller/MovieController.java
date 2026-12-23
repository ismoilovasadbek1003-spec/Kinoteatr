package uz.pdp.movies.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.movies.entity.Movie;
import uz.pdp.movies.service.MovieService;

@Controller
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("movies", movieService.findAll());
        return "/movie/list";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id, HttpServletResponse response) {
        Movie movie = movieService.findById(id);

        Cookie cookie = new Cookie("lastMovie", movie.getTitle());
        cookie.setPath("/");
        response.addCookie(cookie);

        ModelAndView modelAndView = new ModelAndView("movie/view");
        modelAndView.addObject("movie", movie);
        return modelAndView;
    }

}
