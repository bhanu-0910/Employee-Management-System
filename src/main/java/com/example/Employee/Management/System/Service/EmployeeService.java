package com.example.Employee.Management.System.Service;

import com.example.Employee.Management.System.DTO.*;
import com.example.Employee.Management.System.Entity.Employee;
import com.example.Employee.Management.System.JWT.JwtUtil;
import com.example.Employee.Management.System.repo.EmployeeRepo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
    @Autowired
    private EmployeeRepo employeeRepo;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtUtil jwtUtil;

    public String register(RegisterRequest user) {
        if (!user.getPassword().equals(user.getConfirmPassword())) {
            return "Password and Confirm Password do not match";
        }
        if (employeeRepo.existsByEmail(user.getEmail())) {
            return "Email Already Exists";
        }
        if (employeeRepo.existsByEmployeeCode(user.getEmployeeCode())) {
            return "Employee Code Already Exists";
        }
        if (employeeRepo.existsByPhone(user.getPhone())) {
            return "Phone Already Exists";
        }

        Employee employee = new Employee();
        employee.setEmployeeCode(user.getEmployeeCode());
        employee.setFirstName(user.getFirstName());
        employee.setLastName(user.getLastName());
        employee.setEmail(user.getEmail());
        employee.setPassword(passwordEncoder.encode(user.getPassword()));
        employee.setPhone(user.getPhone());
        employee.setGender(user.getGender());
        employee.setAddress(user.getAddress());
        employee.setJoiningDate(user.getJoiningDate());
        employee.setDateOfBirth(user.getDateOfBirth());
        employee.setSalary(user.getSalary());
        employee.setDesignation(user.getDesignation());
        employee.setRole(user.getRole());
        employee.setStatus("ACTIVE");
        employeeRepo.save(employee);
        return "Employee Created";
    }

    public String login(LoginRequest user) {

        if (!employeeRepo.existsByEmail(user.getEmail())) {
            return "Email Not Exists";
        }

        Employee employee = employeeRepo.findByEmail(user.getEmail());

        if (!passwordEncoder.matches(user.getPassword(), employee.getPassword())) {
            return "Wrong Password";
        }

        String token = jwtUtil.generateToken(employee.getEmail());

        System.out.println("Generated Token = " + token);

        return token;
    }

    public String welcome(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtUtil.extractUsername(token);
        Employee employee = employeeRepo.findByEmail(email);
        return "Welcome " + employee.getFirstName();
    }
    public EmployeeResponse getProfile(HttpServletRequest request){
        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtUtil.extractUsername(token);
        Employee employee = employeeRepo.findByEmail(email);
        EmployeeResponse response = new EmployeeResponse();
        response.setEmployeeCode(employee.getEmployeeCode());
        response.setFirstName(employee.getFirstName());
        response.setLastName(employee.getLastName());
        response.setEmail(employee.getEmail());
        response.setPhoneNumber(employee.getPhone());
        response.setAddress(employee.getAddress());
        response.setDateOfBirth(employee.getDateOfBirth());
        response.setJoiningDate(employee.getJoiningDate());
        response.setDesignation(employee.getDesignation());
        return response;
    }
    public String UpdateProfile(HttpServletRequest request, UpdateRequest response) {
        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtUtil.extractUsername(token);
        Employee employee = employeeRepo.findByEmail(email);
        employee.setFirstName(response.getFirstName());
        employee.setLastName(response.getLastName());
        employee.setPhone(response.getPhone());
        employee.setAddress(response.getAddress());
        employee.setGender(response.getGender());
        employeeRepo.save(employee);
        return "Employee Updated";
    }
    public  String UpdatePassword(HttpServletRequest request, ChangePassword user) {
        String authHeader = request.getHeader("Authorization");
        String token = authHeader.substring(7);
        String email = jwtUtil.extractUsername(token);
        Employee employee = employeeRepo.findByEmail(email);
        if(!passwordEncoder.matches(user.getOldPassword(), employee.getPassword())) {
            return "Old Password Do Not Match";
        }
        employee.setPassword(passwordEncoder.encode(user.getNewPassword()));
        employeeRepo.save(employee);
        return "Password Updated";
    }

}
