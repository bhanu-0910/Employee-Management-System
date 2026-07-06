package com.example.Employee.Management.System.controller;

import com.example.Employee.Management.System.DTO.*;
import com.example.Employee.Management.System.Service.EmployeeService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class EmployeeController {
    @Autowired
    private EmployeeService employeeService;
    @PostMapping("/register")
    public String register(@Valid  @RequestBody RegisterRequest user) {
        return employeeService.register(user);
    }
    @PostMapping("/login")
    public String login(@Valid  @RequestBody LoginRequest user) {
        return employeeService.login(user);
    }

    @GetMapping("/profile")
    public EmployeeResponse getProfile(HttpServletRequest request) {
        return employeeService.getProfile(request);
    }
    @PutMapping("/update")
    public String update(HttpServletRequest request,@RequestBody UpdateRequest user) {
        return employeeService.UpdateProfile(request,user);
    }
    @PutMapping("/updatepassword")
    public String updatePassword(HttpServletRequest request, @RequestBody ChangePassword user) {
        return employeeService.UpdatePassword(request,user);
    }


}
