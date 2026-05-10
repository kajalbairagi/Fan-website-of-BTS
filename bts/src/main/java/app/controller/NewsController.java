package app.controller;

import app.model.News;
import app.service.NewsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/news")
public class NewsController {
    @Autowired
    private NewsService newsService;
    
    @GetMapping
    public String getAllNews(Model model) {
        model.addAttribute("newsList", newsService.getAllNews());
        return "news/list";
    }
    
    @GetMapping("/{id}")
    public String getNewsDetail(@PathVariable Long id, Model model) {
        newsService.getNewsById(id).ifPresent(news -> model.addAttribute("news", news));
        return "news/detail";
    }
}
