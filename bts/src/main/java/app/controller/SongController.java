package app.controller;

import app.model.Song;
import app.service.SongService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/songs")
public class SongController {
    @Autowired
    private SongService songService;
    
    @GetMapping
    public String getAllSongs(Model model) {
        model.addAttribute("songs", songService.getAllSongs());
        return "songs/list";
    }
    
    @GetMapping("/{id}")
    public String getSongDetail(@PathVariable Long id, Model model) {
        songService.getSongById(id).ifPresent(song -> model.addAttribute("song", song));
        return "songs/detail";
    }
    
    @GetMapping("/add")
    public String addSongForm(Model model) {
        model.addAttribute("song", new Song());
        return "songs/form";
    }
    
    @PostMapping("/save")
    public String saveSong(@ModelAttribute Song song) {
        songService.saveSong(song);
        return "redirect:/songs";
    }
}
