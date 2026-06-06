package com.recruit.controller;

import com.recruit.model.Resume;
import com.recruit.model.Student;
import com.recruit.service.ResumeService;
import com.recruit.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/resumes")
public class ResumeController {

    private final ResumeService resumeService;
    private final StudentService studentService;

    public ResumeController(ResumeService resumeService, StudentService studentService) {
        this.resumeService = resumeService;
        this.studentService = studentService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("resumes", resumeService.findAll());
        return "students/profile";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("resume", new Resume());
        model.addAttribute("students", studentService.findAll());
        return "students/profile";
    }

    @PostMapping
    public String create(@ModelAttribute Resume resume, RedirectAttributes redirectAttributes) {
        resumeService.create(resume);
        redirectAttributes.addFlashAttribute("success", "简历创建成功");
        return "redirect:/students/profile";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @ModelAttribute Resume resume,
                         RedirectAttributes redirectAttributes) {
        resumeService.update(id, resume);
        redirectAttributes.addFlashAttribute("success", "简历更新成功");
        return "redirect:/students/profile";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        resumeService.delete(id);
        redirectAttributes.addFlashAttribute("success", "简历删除成功");
        return "redirect:/students/profile";
    }
}