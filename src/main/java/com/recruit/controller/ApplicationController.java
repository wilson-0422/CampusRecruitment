package com.recruit.controller;

import com.recruit.model.Application;
import com.recruit.model.Resume;
import com.recruit.service.ApplicationService;
import com.recruit.service.JobService;
import com.recruit.service.ResumeService;
import com.recruit.service.StudentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final JobService jobService;
    private final StudentService studentService;
    private final ResumeService resumeService;

    public ApplicationController(ApplicationService applicationService, JobService jobService,
                                  StudentService studentService, ResumeService resumeService) {
        this.applicationService = applicationService;
        this.jobService = jobService;
        this.studentService = studentService;
        this.resumeService = resumeService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("applications", applicationService.findAll());
        return "applications/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("application", applicationService.findById(id));
        return "applications/detail";
    }

    @GetMapping("/apply/{jobId}")
    public String applyForm(@PathVariable Long jobId, Model model) {
        model.addAttribute("job", jobService.findById(jobId));
        model.addAttribute("students", studentService.findAll());
        return "applications/detail";
    }

    @PostMapping("/apply")
    public String apply(@RequestParam Long jobId, @RequestParam Long studentId,
                        @RequestParam Long resumeId, RedirectAttributes redirectAttributes) {
        applicationService.create(jobId, studentId, resumeId);
        redirectAttributes.addFlashAttribute("success", "投递成功");
        return "redirect:/applications";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status,
                               RedirectAttributes redirectAttributes) {
        applicationService.updateStatus(id, status);
        redirectAttributes.addFlashAttribute("success", "状态更新成功");
        return "redirect:/applications/" + id;
    }
}