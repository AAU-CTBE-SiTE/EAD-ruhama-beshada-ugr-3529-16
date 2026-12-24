package com.craft.springai.controller;

import com.craft.springai.service.AiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
public class AiController {

    private final AiService aiService;

    // Constructor injection of the service
    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    // GET /api/ai/chat?message=Hello
    @GetMapping("/chat")
    public String chat(@RequestParam(defaultValue = "Tell me a fun fact about Ethiopia") String message) {
        return aiService.ask(message);
    }

    // POST /api/ai/chat   body: {"message": "Hello"}
    @PostMapping("/chat")
    public ChatResponse chatPost(@RequestBody ChatRequest request) {
        return new ChatResponse(aiService.ask(request.message()));
    }

    public record ChatRequest(String message) {
    }

    public record ChatResponse(String reply) {
    }
}
