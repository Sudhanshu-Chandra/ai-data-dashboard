package com.ai.dashboard.data_analyst_dashboard.controller;

import com.ai.dashboard.data_analyst_dashboard.service.AIService;
import com.ai.dashboard.data_analyst_dashboard.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// DEPRECATED: Use AIQueryController instead
@RestController
@RequestMapping("/api/ai/legacy")
public class AIController {

        @Autowired
        private AIService aiService;

        @Autowired
        private EmployeeService employeeService;

        @PostMapping("/query")
        public Object handleQuery(@RequestBody String query) {

            String aiResult = aiService.processQuery(query);

            if (aiResult.contains("filter_salary")) {
                return employeeService.filterBySalary(5000);
            }

            return "Not supported";
        }
    }

