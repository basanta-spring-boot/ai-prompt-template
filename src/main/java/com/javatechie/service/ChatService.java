package com.javatechie.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ChatService {

    private final ChatClient chatClient;

    public ChatService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }

    public String askQuestion(String question) {
        return chatClient.prompt(question)
                .call()
                .content();
    }

    public Flux<String> askQuestionStream(String question) {
        return chatClient.prompt(question)
                .stream()
                .content();
    }
}
