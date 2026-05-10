package app.controller;

import app.model.Award;
import app.service.AwardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/awards")
public class AwardController {
    @Autowired
    private AwardService awardService;
    
    @GetMapping
    public String getAllAwards(Model model) {
        model.addAttribute("awards", awardService.getAllAwards());
        return "awards/list";
    }
    
    @GetMapping("/{id}")
    public String getAwardDetail(@PathVariable Long id, Model model) {
        awardService.getAwardById(id).ifPresent(award -> model.addAttribute("award", award));
        return "awards/detail";
    }
}
