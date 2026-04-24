package com.ai.dashboard.data_analyst_dashboard.ai;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/ai")
public class AIQueryController {

    @Autowired
    private AIQueryService aiQueryService;

    @PostMapping("/query")
    public Map<String, Object> query(@RequestBody Map<String, String> body) {
        String question = body.get("question");
        return aiQueryService.processQuery(question);
    }
}
