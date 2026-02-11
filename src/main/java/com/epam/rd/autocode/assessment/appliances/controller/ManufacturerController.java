package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.dto.request.ManufacturerRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ManufacturerResponseDto;
import com.epam.rd.autocode.assessment.appliances.service.ManufacturerService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping(path = "/manufacture")
public class ManufacturerController {
    @Autowired
    private ManufacturerService manufacturerService;

    @GetMapping(path = "/manufacturers")
    public String getAllManufactures(@RequestParam(defaultValue = "0") int page,
                                     @RequestParam(defaultValue = "15") int size,
                                     @RequestParam(defaultValue = "id") String sort,
                                     Model model) {
        List<ManufacturerResponseDto> manufacturerResponseDto = manufacturerService.getAllManufacturers(page, size, sort);
        model.addAttribute("manufacturers", manufacturerResponseDto);
        return "manufacture/manufacturers";
    }

    @GetMapping("/newManufacture")
    public String createManufactureForm(Model model) {
        model.addAttribute("manufacture", new ManufacturerRequestDto());
        return "manufacture/manufacturers";
    }

    @PostMapping("/manufacturers/add-manufacture")
    public String createManufacture(@ModelAttribute("appliance") @Valid ManufacturerRequestDto manufacturerRequestDto,
                                    BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "appliance/newAppliance";
        }

        manufacturerService.createManufacturer(manufacturerRequestDto);
        return "redirect:/manufacture/manufacturers";
    }

    @PostMapping("/create")
    public ResponseEntity<ManufacturerResponseDto> createManufacturer(@RequestBody @Valid ManufacturerRequestDto manufacturerRequestDto) {
        ManufacturerResponseDto manufacturerResponseDto = manufacturerService.createManufacturer(manufacturerRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(manufacturerResponseDto);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ManufacturerResponseDto> updateManufacturer(@PathVariable("id") Long id,
                                                                      @RequestBody @Valid ManufacturerRequestDto manufacturerRequestDto) {
        ManufacturerResponseDto manufacturerResponseDto = manufacturerService.updateManufacturer(id, manufacturerRequestDto);
        return ResponseEntity.status(HttpStatus.OK).body(manufacturerResponseDto);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteManufacturer(@PathVariable Long id) {
        manufacturerService.deleteManufacturer(id);
    }
}
