package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.dto.response.ApplianceResponseDto;
import com.epam.rd.autocode.assessment.appliances.service.ApplianceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class IndexController {
    @Autowired
    private ApplianceService applianceService;

    @GetMapping("/")
    public String index(Model model) {
        List<ApplianceResponseDto> appliances = applianceService.getAllAppliances(0, 100, "id");
        model.addAttribute("appliances", appliances);
        return "index";
    }
}
