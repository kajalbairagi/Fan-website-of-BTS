package app.controller;

import app.model.Video;
import app.service.VideoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/videos")
public class VideoController {
    @Autowired
    private VideoService videoService;
    
    @GetMapping
    public String getAllVideos(Model model) {
        model.addAttribute("videos", videoService.getAllVideos());
        return "videos/list";
    }
    
    @GetMapping("/{id}")
    public String getVideoDetail(@PathVariable Long id, Model model) {
        videoService.getVideoById(id).ifPresent(video -> model.addAttribute("video", video));
        return "videos/detail";
    }
}
