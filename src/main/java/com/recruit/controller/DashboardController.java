package com.recruit.controller;

import com.recruit.service.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    private final CompanyService companyService;
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final InterviewService interviewService;
    private final OfferService offerService;

    public DashboardController(CompanyService companyService, JobService jobService,
                               ApplicationService applicationService, InterviewService interviewService,
                               OfferService offerService) {
        this.companyService = companyService;
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.interviewService = interviewService;
        this.offerService = offerService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("openJobs", jobService.findByStatus("OPEN"));
        model.addAttribute("companyCount", companyService.findAll().size());
        model.addAttribute("jobCount", jobService.findAll().size());
        return "index";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("companyCount", companyService.findAll().size());
        model.addAttribute("jobCount", jobService.findAll().size());
        model.addAttribute("applicationCount", applicationService.findAll().size());
        model.addAttribute("interviewCount", interviewService.findAll().size());
        model.addAttribute("offerCount", offerService.findAll().size());
        model.addAttribute("companies", companyService.findAll());
        model.addAttribute("jobs", jobService.findAll());
        model.addAttribute("applications", applicationService.findAll());
        return "admin/dashboard";
    }
}