package com.recruit.controller;

import com.recruit.dto.InterviewDTO;
import com.recruit.model.Application;
import com.recruit.model.Interview;
import com.recruit.service.ApplicationService;
import com.recruit.service.InterviewService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/interviews")
public class InterviewController {

    private final InterviewService interviewService;
    private final ApplicationService applicationService;

    public InterviewController(InterviewService interviewService, ApplicationService applicationService) {
        this.interviewService = interviewService;
        this.applicationService = applicationService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("interviews", interviewService.findAll());
        return "interviews/list";
    }

    @GetMapping("/schedule")
    public String scheduleForm(Model model) {
        model.addAttribute("interviewDTO", new InterviewDTO());
        model.addAttribute("applications", applicationService.findAll());
        return "interviews/schedule";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("interviewDTO") InterviewDTO dto,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("applications", applicationService.findAll());
            return "interviews/schedule";
        }
        Application application = applicationService.findById(dto.getApplicationId());
        Interview interview = new Interview();
        interview.setApplication(application);
        interview.setInterviewer(dto.getInterviewer());
        interview.setInterviewType(dto.getInterviewType());
        interview.setScheduledTime(dto.getScheduledTime());
        interview.setLocation(dto.getLocation());
        interview.setDescription(dto.getDescription());
        interview.setStatus("SCHEDULED");
        interviewService.create(interview);
        applicationService.updateStatus(dto.getApplicationId(), "INTERVIEWING");
        redirectAttributes.addFlashAttribute("success", "面试安排成功");
        return "redirect:/interviews";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status,
                               RedirectAttributes redirectAttributes) {
        Interview interview = interviewService.findById(id);
        interview.setStatus(status);
        interviewService.update(id, interview);
        if ("PASSED".equals(status)) {
            applicationService.updateStatus(interview.getApplication().getId(), "INTERVIEW_PASSED");
        } else if ("REJECTED".equals(status)) {
            applicationService.updateStatus(interview.getApplication().getId(), "INTERVIEW_REJECTED");
        }
        redirectAttributes.addFlashAttribute("success", "面试状态更新成功");
        return "redirect:/interviews";
    }
}