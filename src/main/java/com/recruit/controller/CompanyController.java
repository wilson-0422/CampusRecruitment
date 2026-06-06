package com.recruit.controller;

import com.recruit.model.Company;
import com.recruit.service.CompanyService;
import com.recruit.service.JobService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/companies")
public class CompanyController {

    private final CompanyService companyService;
    private final JobService jobService;

    public CompanyController(CompanyService companyService, JobService jobService) {
        this.companyService = companyService;
        this.jobService = jobService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("companies", companyService.findAll());
        return "companies/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Company company = companyService.findById(id);
        model.addAttribute("company", company);
        model.addAttribute("jobs", jobService.findByCompanyId(id));
        return "companies/detail";
    }

    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("company", new Company());
        return "companies/create";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute Company company, BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "companies/create";
        }
        company.setStatus("ACTIVE");
        companyService.create(company);
        redirectAttributes.addFlashAttribute("success", "公司注册成功");
        return "redirect:/companies";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("company", companyService.findById(id));
        return "companies/create";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id, @Valid @ModelAttribute Company company,
                         BindingResult result, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "companies/create";
        }
        companyService.update(id, company);
        redirectAttributes.addFlashAttribute("success", "公司信息更新成功");
        return "redirect:/companies/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        companyService.delete(id);
        redirectAttributes.addFlashAttribute("success", "公司删除成功");
        return "redirect:/companies";
    }
}