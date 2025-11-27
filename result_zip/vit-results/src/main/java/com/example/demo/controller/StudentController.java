package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.demo.model.StudentResult;
import com.example.demo.service.StudentResultService;

import jakarta.validation.Valid;

@Controller
public class StudentController {

    private final StudentResultService service;

    public StudentController(StudentResultService service) {
        this.service = service;
    }

    @GetMapping({"/", "/add"})
    public String showForm(Model model) {
        model.addAttribute("student", new StudentResult());
        return "index";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute("student") @Valid StudentResult student,
                              BindingResult br, Model model) {
        if (br.hasErrors()) {
            return "index";
        }
        service.save(student);
        return "redirect:/list";
    }

    @GetMapping("/list")
    public String listStudents(Model model) {
        model.addAttribute("students", service.findAll());
        return "list";
    }

    @GetMapping("/certificate/{id}")
    public String showCertificate(@PathVariable Long id, Model model) {
        StudentResult s = service.findById(id);
        if (s == null) {
            return "redirect:/list";
        }
        model.addAttribute("student", s);
        return "certificate";
    }
}

