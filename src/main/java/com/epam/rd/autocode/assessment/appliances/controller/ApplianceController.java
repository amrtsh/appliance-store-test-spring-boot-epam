package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.dto.request.ApplianceRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ApplianceResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Category;
import com.epam.rd.autocode.assessment.appliances.model.Manufacturer;
import com.epam.rd.autocode.assessment.appliances.model.PowerType;
import com.epam.rd.autocode.assessment.appliances.repository.ManufacturerRepository;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;
import com.epam.rd.autocode.assessment.appliances.service.OrderService;
import com.epam.rd.autocode.assessment.appliances.service.impl.ApplianceServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.ManufacturerServiceImpl;
import jakarta.persistence.EntityNotFoundException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

@Controller
@RequestMapping(path = "/appliance")
public class ApplianceController {
    @Autowired
    private ApplianceServiceImpl applianceService;
    @Autowired
    private ManufacturerRepository manufacturerRepository;
    @Autowired
    private OrderService orderService;

    @GetMapping("/appliances")
    public String getAll(@RequestParam(defaultValue = "0") int page,
                         @RequestParam(defaultValue = "15") int size,
                         @RequestParam(defaultValue = "id") String sort,
                         Model model) {

        List<ApplianceResponseDto> applianceResponseDtos = applianceService.getAllAppliances(page, size, sort);
        model.addAttribute("appliances", applianceResponseDtos);
        return "appliance/appliances";
    }

    @GetMapping("/getById/{id}")
    public void getApplianceById(@PathVariable(name = "id") Long id, Model model) {
        ApplianceResponseDto applianceResponseDto = applianceService.getApplianceById(id).orElseThrow(() -> new EntityNotFoundException("Appliance not found"));
        model.addAttribute("appliance", applianceResponseDto);
    }

    @GetMapping("/newAppliance")
    public String createApplianceForm(Model model) {
        model.addAttribute("appliance", new ApplianceRequestDto());
        model.addAttribute("categories", Category.values());
        model.addAttribute("manufacturers", manufacturerRepository.findAll());
        model.addAttribute("powerTypes", PowerType.values());
        return "appliance/newAppliance";  // newAppliance.html
    }

    @PostMapping("/appliances/add-appliance")
    public String createAppliance(@ModelAttribute("appliance") @Valid ApplianceRequestDto applianceRequestDto,
                                  BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "appliance/newAppliance";
        }

        applianceService.createAppliance(applianceRequestDto);
        return "redirect:/appliance/appliances";
    }

    //this method was realized in CartController
//    @PostMapping("/add-into-order")
//    public String addApplianceToOrder(@RequestParam("ordersId") Long ordersId,
//                                      @RequestParam("applianceId") Long applianceId,
//                                      @RequestParam("numbers") int numbers,
//                                      @RequestParam("price") BigDecimal price) {
//        orderService.addApplianceToOrder(ordersId, applianceId, numbers, price);
//        return "redirect:/order/orders/" + ordersId + "/edit";
//    }

    @PostMapping("/{id}/delete")
    public String deleteAppliance(@PathVariable Long id) {
        applianceService.deleteAppliance(id);
        return "redirect:/appliance/appliances";
    }

    @PostMapping("/appliances/{id}/edit")
    public String updateAppliance(@PathVariable("id") Long id,
                                  @ModelAttribute("appliance") @Valid ApplianceRequestDto applianceRequestDto,
                                  BindingResult bindingResult) {

        if (bindingResult.hasErrors()) {
            return "/appliance/editAppliance"; // need to create html form for editing appliance
        }

        applianceService.updateAppliance(id, applianceRequestDto);
        return "redirect:/appliance/appliances";
    }
}
