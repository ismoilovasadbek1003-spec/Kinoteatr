package uz.pdp.seances.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.ModelAndView;
import uz.pdp.movies.entity.Movie;
import uz.pdp.seances.entity.Seance;
import uz.pdp.seances.service.SeanceService;
import uz.pdp.tickets.dto.TicketDto;
import uz.pdp.tickets.entity.Ticket;
import uz.pdp.tickets.service.TicketService;

@Controller
@RequestMapping("/seances")
public class SeanceController {

    private final SeanceService seanceService;
    private final TicketService ticketService;

    public SeanceController(SeanceService seanceService, TicketService ticketService) {
        this.seanceService = seanceService;
        this.ticketService = ticketService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("seances", seanceService.findAll());
        return "/seance/list";
    }

    @GetMapping("/{id}")
    public ModelAndView view(@PathVariable("id") Integer id, HttpServletResponse response) {
        Seance seance = seanceService.findById(id);
        ModelAndView modelAndView = new ModelAndView("seance/view");
        modelAndView.addObject("seance", seance);
        return modelAndView;
    }

    @GetMapping("/add")
    public String addPage() {
        return "ticket/add";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute TicketDto ticketDto) {
        ticketService.save(ticketDto);
        return "redirect:/{id}";
    }

}
