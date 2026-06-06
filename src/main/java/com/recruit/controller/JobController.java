package com.recruit.controller;

import com.recruit.dto.JobDTO;
import com.recruit.model.Company;
import com.recruit.model.Job;
import com.recruit.service.CompanyService;
import com.recruit.service.JobService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final CompanyService companyService;

    public JobController(JobService jobService, CompanyService companyService) {
        this.jobService = jobService;
        this.companyService = companyService;
    }

    @GetMapping
    public String list(@RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String category,
                       @RequestParam(required = false) String location,
                       Model model) {
        model.addAttribute("jobs", jobService.search(keyword, category, location));
        model.addAttribute("keyword", keyword);
        model.addAttribute("category", category);
        model.addAttribute("location", location);
        return "jobs/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("job", jobService.findById(id));
        return "jobs/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("jobDTO", new JobDTO());
        model.addAttribute("companies", companyService.findAll());
        return "jobs/create";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("jobDTO") JobDTO dto, BindingResult result,
                         Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("companies", companyService.findAll());
            return "jobs/create";
        }
        Company company = companyService.findById(dto.getCompanyId());
        Job job = new Job();
        job.setTitle(dto.getTitle());
        job.setCompany(company);
        job.setDepartment(dto.getDepartment());
        job.setCategory(dto.getCategory());
        job.setLocation(dto.getLocation());
        job.setDescription(dto.getDescription());
        job.setRequirement(dto.getRequirement());
        job.setSalaryMin(dto.getSalaryMin());
        job.setSalaryMax(dto.getSalaryMax());
        job.setHeadcount(dto.getHeadcount());
        job.setEducation(dto.getEducation());
        job.setStatus("OPEN");
        job.setPublishDate(dto.getPublishDate());
        jobService.create(job);
        redirectAttributes.addFlashAttribute("success", "岗位发布成功");
        return "redirect:/jobs";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        Job job = jobService.findById(id);
        JobDTO dto = new JobDTO();
        dto.setTitle(job.getTitle());
        dto.setCompanyId(job.getCompany().getId());
        dto.setDepartment(job.getDepartment());
        dto.setCategory(job.getCategory());
        dto.setLocation(job.getLocation());
        dto.setDescription(job.getDescription());
        dto.setRequirement(job.getRequirement());
        dto.setSalaryMin(job.getSalaryMin());
        dto.setSalaryMax(job.getSalaryMax());
        dto.setHeadcount(job.getHeadcount());
        dto.setEducation(job.getEducation());
        model.addAttribute("jobDTO", dto);
        model.addAttribute("companies", companyService.findAll());
        model.addAttribute("jobId", id);
        return "jobs/create";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute("jobDTO") JobDTO dto,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("companies", companyService.findAll());
            model.addAttribute("jobId", id);
            return "jobs/create";
        }
        Job job = jobService.findById(id);
        job.setTitle(dto.getTitle());
        job.setDepartment(dto.getDepartment());
        job.setCategory(dto.getCategory());
        job.setLocation(dto.getLocation());
        job.setDescription(dto.getDescription());
        job.setRequirement(dto.getRequirement());
        job.setSalaryMin(dto.getSalaryMin());
        job.setSalaryMax(dto.getSalaryMax());
        job.setHeadcount(dto.getHeadcount());
        job.setEducation(dto.getEducation());
        if (dto.getCompanyId() != null) {
            job.setCompany(companyService.findById(dto.getCompanyId()));
        }
        jobService.update(id, job);
        redirectAttributes.addFlashAttribute("success", "岗位更新成功");
        return "redirect:/jobs/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        jobService.delete(id);
        redirectAttributes.addFlashAttribute("success", "岗位删除成功");
        return "redirect:/jobs";
    }
}