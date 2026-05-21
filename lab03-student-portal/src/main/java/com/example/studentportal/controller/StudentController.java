package com.example.studentportal.controller;

import com.example.studentportal.model.Student;
import com.example.studentportal.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @GetMapping
    public String listStudents(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "student/list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("pageTitle", "Add New Student");
        return "student/form";
    }

    @PostMapping
    public String createStudent(@Valid @ModelAttribute Student student,
                                BindingResult result, Model model,
                                RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Add New Student");
            return "student/form";
        }
        service.createStudent(student);
        redirectAttrs.addFlashAttribute("successMessage", "Student created successfully!");
        return "redirect:/students";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable Long id, Model model) {
        service.getStudentById(id).ifPresent(s -> {
            model.addAttribute("student", s);
            model.addAttribute("pageTitle", "Edit Student");
        });
        return "student/form";
    }

    @PostMapping("/{id}")
    public String updateStudent(@PathVariable Long id,
                                @Valid @ModelAttribute Student student,
                                BindingResult result, Model model,
                                RedirectAttributes redirectAttrs) {
        if (result.hasErrors()) {
            model.addAttribute("pageTitle", "Edit Student");
            return "student/form";
        }
        service.updateStudent(id, student);
        redirectAttrs.addFlashAttribute("successMessage", "Student updated successfully!");
        return "redirect:/students";
    }

    @GetMapping("/{id}/delete")
    public String deleteStudent(@PathVariable Long id, RedirectAttributes redirectAttrs) {
        service.deleteStudent(id);
        redirectAttrs.addFlashAttribute("successMessage", "Student deleted successfully!");
        return "redirect:/students";
    }
}
