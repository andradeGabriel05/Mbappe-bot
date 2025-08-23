package com.glandrade.mbappe.controllers;

import com.glandrade.mbappe.dtos.MessageRequest;
import com.glandrade.mbappe.services.GeminiModelService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/gemini")
public class GeminiModelController {

    private GeminiModelService geminiModelService;

    public GeminiModelController(GeminiModelService geminiModelService) {
        this.geminiModelService = geminiModelService;
    }

    @PostMapping("/reply-message-received")
    private ResponseEntity<String> replyMessageReceived(@RequestBody MessageRequest message) {
        String response = geminiModelService.replyMessageReceived(message.message());
        System.out.println("GeminiModelService::replyMessageReceived: " + response);
        return ResponseEntity.ok(response);
    }
}
