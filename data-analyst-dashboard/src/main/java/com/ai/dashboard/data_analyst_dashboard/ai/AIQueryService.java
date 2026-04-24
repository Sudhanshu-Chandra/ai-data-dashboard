package com.ai.dashboard.data_analyst_dashboard.ai;

import com.ai.dashboard.data_analyst_dashboard.service.EmployeeService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AIQueryService {

    @Autowired
    private OpenAIService openAIService;

    @Autowired
    private EmployeeService employeeService;

    private final ObjectMapper mapper = new ObjectMapper();

    public Map<String, Object> processQuery(String userQuestion) {
        try {
            String aiResponse = openAIService.askAI(userQuestion);
            Map<String, Object> parsed = mapper.readValue(aiResponse, Map.class);

            String action = (String) parsed.get("action");
            String insight = (String) parsed.get("insight");
            Object value = parsed.get("value");

            Object data = switch (action) {
                case "GET_ALL" -> employeeService.getAll();
                case "FILTER_SALARY" -> employeeService.filterBySalary(toDouble(value));
                case "FILTER_AGE" -> employeeService.filterByAge(toInt(value));
                case "AVG_SALARY" -> employeeService.getAverageSalary();
                case "COUNT" -> employeeService.countEmployees();
                case "TOTAL_SALARY" -> employeeService.getTotalSalary();
                case "GROUP_AGE" -> employeeService.groupByAge();
                case "GROUP_SALARY" -> employeeService.groupBySalaryRange();
                default -> null;
            };

            return Map.of(
                    "action", action,
                    "insight", insight != null ? insight : "",
                    "data", data != null ? data : List.of()
            );

        } catch (Exception e) {
            e.printStackTrace();
            return Map.of(
                    "action", "ERROR",
                    "insight", "Error: " + e.getMessage(),
                    "data", List.of()
            );
        }
    }

    private double toDouble(Object val) {
        if (val == null) return 0;
        return Double.parseDouble(val.toString());
    }

    private int toInt(Object val) {
        if (val == null) return 0;
        return Integer.parseInt(val.toString());
    }
}
