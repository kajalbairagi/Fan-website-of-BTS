package app.controller;

import app.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {
    @Autowired
    private SongService songService;
    
    @Autowired
    private VideoService videoService;
    
    @Autowired
    private NewsService newsService;
    
    @Autowired
    private ConcertService concertService;
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("songs", songService.getAllSongs());
        model.addAttribute("videos", videoService.getAllVideos());
        model.addAttribute("news", newsService.getAllNews());
        model.addAttribute("concerts", concertService.getAllConcerts());
        return "index";
    }
}
