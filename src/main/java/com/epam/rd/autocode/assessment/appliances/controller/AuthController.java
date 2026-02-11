package com.epam.rd.autocode.assessment.appliances.controller;

import com.epam.rd.autocode.assessment.appliances.config.jwt.JwtCookieUtil;
import com.epam.rd.autocode.assessment.appliances.config.jwt.JwtUtil;
import com.epam.rd.autocode.assessment.appliances.dto.request.LoginRequest;
import com.epam.rd.autocode.assessment.appliances.dto.request.auth.ClientAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.request.auth.EmployeeAuthDto;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;
import com.epam.rd.autocode.assessment.appliances.service.EmployeeService;
import com.epam.rd.autocode.assessment.appliances.service.impl.ClientServiceImpl;
import com.epam.rd.autocode.assessment.appliances.service.impl.CustomOAuth2UserService;
import com.epam.rd.autocode.assessment.appliances.service.impl.CustomUserDetailsService;
import com.epam.rd.autocode.assessment.appliances.service.impl.EmployeeServiceImpl;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class AuthController {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private JwtCookieUtil jwtCookieUtil;
    @Autowired
    private ClientService clientService;
    @Autowired
    private EmployeeService employeeService;
    @Autowired
    private EmployeeServiceImpl employeeServiceImpl;
    @Autowired
    private ClientServiceImpl clientServiceImpl;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private CustomUserDetailsService customUserDetailsService;
    @Autowired
    private CustomOAuth2UserService customOAuth2UserService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletResponse response) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword()));

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(request.getEmail());
        String token = jwtUtil.generateToken(userDetails);

        jwtCookieUtil.addJwtToCookie(response, token);

        return ResponseEntity.ok("Logged in");
    }

    @GetMapping("/logout")
    public String logout(HttpServletResponse response) {
        jwtCookieUtil.clearJwtCookie(response);
        SecurityContextHolder.clearContext();
        return "redirect:/";
    }

    @GetMapping("/customLogin")
    public String loginWithPassword() {
        System.out.println("Serving customLogin page");
        return "customLogin";
    }

    @GetMapping("/employees/add")
    public String createEmployeeForm(Model model) {
        model.addAttribute("employee", new ClientAuthDto());
        return "employee/newEmployee";
    }

    @PostMapping("/employees/add-employee")
    public String createClient(@ModelAttribute("employee") @Valid EmployeeAuthDto employeeAuthDto,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "employee/newEmployee";
        }
        if (employeeService.findEmployeeByEmail(employeeAuthDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User already exists with this email.");
        }

        employeeServiceImpl.registerEmployee(employeeAuthDto);
        return "redirect:/client/clients";
    }

    @GetMapping("/client/newClient")
    public String createClientForm(Model model) {
        model.addAttribute("client", new ClientAuthDto());
        return "client/newClient";
    }

    @PostMapping("/client/register")
    public String createClient(@ModelAttribute("client") @Valid ClientAuthDto clientAuthDto,
                               BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return "client/newClient";
        }

        if (clientService.findClientByEmail(clientAuthDto.getEmail()).isPresent()) {
            throw new IllegalArgumentException("User already exists with this email.");
        }

        clientServiceImpl.registerClient(clientAuthDto);
        return "redirect:/";
    }
}
