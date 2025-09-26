package com.vemucollege.controller;

import com.vemucollege.model.Course;
import com.vemucollege.service.CourseService;
import com.vemucollege.service.StorageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private StorageService storageService;

    @Autowired
    private CourseService courseService;

    @GetMapping("/upload")
    public String uploadForm() {
        return "admin-upload";
    }

    @PostMapping("/upload")
    public String handleFileUpload(@RequestParam("file") MultipartFile file, @RequestParam("courseName") String courseName, Model model) {
        if (file.isEmpty() || !"application/pdf".equals(file.getContentType())) {
            model.addAttribute("error", "Please upload a valid PDF file.");
            return "admin-upload";
        }
        storageService.store(file);

        Course course = new Course(courseName, file.getOriginalFilename());
        courseService.save(course);

        model.addAttribute("message", "File uploaded successfully");
        return "admin-upload";
    }
}
