package com.glandrade.mbappe.services;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiModelService {
//    @Value("${spring.ai.openai.api-key}")
//    private String GEMINI_API_KEY;

    private final ChatClient chatClient;

    public GeminiModelService(ChatClient.Builder builder) {
        this.chatClient = builder.build();
    }

    public String replyMessageReceived(String message) {
        return chatClient.prompt()
                .user(
                        "Irei mandar uma mensagem e você deverá respondê-la. Se ela estiver vazia, apenas mande um emoji de joinha" +
                                "Você deverá escolher a melhor resposta e não dar alternativas de resposta." +
                        "Não se preocupe se você não tem o contexto da conversa. " +
                        "Responda do jeito que achar melhor, porém ache um jeito de continuar a conversa. " +
                                "A mensagem que você deverá responder é: " + message)
                .call().content();
    }

}
