package com.ai.dashboard.data_analyst_dashboard.controller;

import com.ai.dashboard.data_analyst_dashboard.model.Employee;
import com.ai.dashboard.data_analyst_dashboard.service.EmployeeService;
import com.ai.dashboard.data_analyst_dashboard.util.CSVHelper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/file")
public class FileController {

    @Autowired
    private EmployeeService service;

    @PostMapping("/upload")
    public List<Employee> uploadFile(@RequestParam("file") MultipartFile file) {
        List<Employee> list = CSVHelper.readCSV(file);
        return service.saveAll(list);
    }


    @GetMapping("/all")
    public List<Employee> getAll() {
        return service.getAll();
    }

    @GetMapping("/filter/salary/{amount}")
    public List<Employee> filterSalary(@PathVariable double amount) {
        return service.filterBySalary(amount);
    }

    @GetMapping("/filter/age/{age}")
    public List<Employee> filterAge(@PathVariable int age) {
        return service.filterByAge(age);
    }

    @GetMapping("/avg-salary")
    public double avgSalary() {
        return service.getAverageSalary();
    }

    @GetMapping("/total-salary")
    public double totalSalary() {
        return service.getTotalSalary();
    }

    @GetMapping("/count")
    public long count() {
        return service.countEmployees();
    }

    @GetMapping("/group/age")
    public Map<Integer, List<Employee>> groupByAge() {
        return service.groupByAge();
    }

    @GetMapping("/group/salary")
    public Map<String, List<Employee>> groupBySalary() {
        return service.groupBySalaryRange();
    }
}