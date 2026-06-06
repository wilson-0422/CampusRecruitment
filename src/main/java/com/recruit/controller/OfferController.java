package com.recruit.controller;

import com.recruit.dto.OfferDTO;
import com.recruit.model.Application;
import com.recruit.model.Offer;
import com.recruit.service.ApplicationService;
import com.recruit.service.OfferService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/offers")
public class OfferController {

    private final OfferService offerService;
    private final ApplicationService applicationService;

    public OfferController(OfferService offerService, ApplicationService applicationService) {
        this.offerService = offerService;
        this.applicationService = applicationService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("offers", offerService.findAll());
        return "offers/list";
    }

    @GetMapping("/create")
    public String createForm(@RequestParam(required = false) Long applicationId, Model model) {
        OfferDTO dto = new OfferDTO();
        if (applicationId != null) {
            dto.setApplicationId(applicationId);
            Application app = applicationService.findById(applicationId);
            dto.setPosition(app.getJob().getTitle());
            dto.setSalary(app.getJob().getSalaryMin());
        }
        model.addAttribute("offerDTO", dto);
        model.addAttribute("applications", applicationService.findAll());
        return "offers/list";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("offerDTO") OfferDTO dto,
                         BindingResult result, Model model, RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("applications", applicationService.findAll());
            return "offers/list";
        }
        Application application = applicationService.findById(dto.getApplicationId());
        Offer offer = new Offer();
        offer.setApplication(application);
        offer.setSalary(dto.getSalary());
        offer.setPosition(dto.getPosition());
        offer.setDepartment(dto.getDepartment());
        offer.setStartDate(dto.getStartDate());
        offer.setDescription(dto.getDescription());
        offer.setStatus("SENT");
        offerService.create(offer);
        applicationService.updateStatus(dto.getApplicationId(), "OFFERED");
        redirectAttributes.addFlashAttribute("success", "Offer发送成功");
        return "redirect:/offers";
    }

    @PostMapping("/{id}/status")
    public String updateStatus(@PathVariable Long id, @RequestParam String status,
                               RedirectAttributes redirectAttributes) {
        Offer offer = offerService.findById(id);
        offer.setStatus(status);
        offerService.update(id, offer);
        if ("ACCEPTED".equals(status)) {
            applicationService.updateStatus(offer.getApplication().getId(), "HIRED");
        }
        redirectAttributes.addFlashAttribute("success", "Offer状态更新成功");
        return "redirect:/offers";
    }
}