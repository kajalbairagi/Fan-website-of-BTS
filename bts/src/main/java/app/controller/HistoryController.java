package app.controller;

import app.model.History;
import app.service.HistoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/history")
public class HistoryController {
    @Autowired
    private HistoryService historyService;
    
    @GetMapping
    public String getAllHistory(Model model) {
        model.addAttribute("histories", historyService.getAllHistory());
        return "history/list";
    }
    
    @GetMapping("/{id}")
    public String getHistoryDetail(@PathVariable Long id, Model model) {
        historyService.getHistoryById(id).ifPresent(history -> model.addAttribute("history", history));
        return "history/detail";
    }
}
