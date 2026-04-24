package com.ai.dashboard.data_analyst_dashboard.util;

import com.ai.dashboard.data_analyst_dashboard.model.Employee;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

public class CSVHelper {

    public static List<Employee> readCSV(MultipartFile file) {
        List<Employee> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(file.getInputStream()))) {

            String line;
            boolean isFirstLine = true;

            while ((line = br.readLine()) != null) {

                if (isFirstLine) {
                    isFirstLine = false;
                    continue;
                }

                String[] data = line.split(",");

                Employee emp =  new Employee(
                        data[0],
                        Integer.parseInt(data[1]),
                        Double.parseDouble(data[2])
                );

                list.add(emp);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return list;
    }
}