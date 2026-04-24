package com.ai.dashboard.data_analyst_dashboard.service;

import com.ai.dashboard.data_analyst_dashboard.model.Employee;
import com.ai.dashboard.data_analyst_dashboard.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public List<Employee> saveAll(List<Employee> employees) {
        return repo.saveAll(employees);
    }

    public List<Employee> getAll() {
        return repo.findAll();
    }

    public List<Employee> filterBySalary(double amount) {
        return repo.findAll()
                .stream()
                .filter(e -> e.getSalary() > amount)
                .toList();
    }

    public List<Employee> filterByAge(int age) {
        return repo.findAll()
                .stream()
                .filter(e -> e.getAge() > age)
                .toList();
    }

    public double getAverageSalary() {
        return repo.findAll()
                .stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0.0);
    }

    public double getTotalSalary() {
        return repo.findAll()
                .stream()
                .mapToDouble(Employee::getSalary)
                .sum();
    }
    public long countEmployees() {
        return repo.count();
    }
    public Map<Integer, List<Employee>> groupByAge() {
        return repo.findAll()
                .stream()
                .collect(Collectors.groupingBy(Employee::getAge));
    }

    public Map<String, List<Employee>> groupBySalaryRange() {
        return repo.findAll()
                .stream()
                .collect(Collectors.groupingBy(e -> {
                    if (e.getSalary() < 5000) return "Low";
                    else if (e.getSalary() < 10000) return "Medium";
                    else return "High";
                }));
    }
}