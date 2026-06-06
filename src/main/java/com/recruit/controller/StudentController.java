package com.recruit.controller;

import com.recruit.model.Student;
import com.recruit.service.ResumeService;
import com.recruit.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final ResumeService resumeService;

    public StudentController(StudentService studentService, ResumeService resumeService) {
        this.studentService = studentService;
        this.resumeService = resumeService;
    }

    @GetMapping("/profile")
    public String profile(Model model) {
        model.addAttribute("students", studentService.findAll());
        return "students/profile";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.findById(id));
        model.addAttribute("resumes", resumeService.findByStudentId(id));
        return "students/profile";
    }

    @PostMapping
    public String create(@ModelAttribute Student student, RedirectAttributes redirectAttributes) {
        studentService.create(student);
        redirectAttributes.addFlashAttribute("success", "学生信息创建成功");
        return "redirect:/students/profile";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Student student,
                         RedirectAttributes redirectAttributes) {
        studentService.update(id, student);
        redirectAttributes.addFlashAttribute("success", "学生信息更新成功");
        return "redirect:/students/" + id;
    }
}