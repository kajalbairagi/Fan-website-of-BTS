package app.controller;

import app.model.Concert;
import app.service.ConcertService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/concerts")
public class ConcertController {
    @Autowired
    private ConcertService concertService;
    
    @GetMapping
    public String getAllConcerts(Model model) {
        model.addAttribute("concerts", concertService.getAllConcerts());
        return "concerts/list";
    }
    
    @GetMapping("/{id}")
    public String getConcertDetail(@PathVariable Long id, Model model) {
        concertService.getConcertById(id).ifPresent(concert -> model.addAttribute("concert", concert));
        return "concerts/detail";
    }
}
