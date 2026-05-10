package app.controller;

import app.model.Image;
import app.service.ImageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/images")
public class ImageController {
    @Autowired
    private ImageService imageService;
    
    @GetMapping
    public String getAllImages(Model model) {
        model.addAttribute("images", imageService.getAllImages());
        return "images/list";
    }
    
    @GetMapping("/{id}")
    public String getImageDetail(@PathVariable Long id, Model model) {
        imageService.getImageById(id).ifPresent(image -> model.addAttribute("image", image));
        return "images/detail";
    }
}
