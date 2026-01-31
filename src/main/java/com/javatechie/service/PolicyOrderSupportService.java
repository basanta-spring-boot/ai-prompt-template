package com.javatechie.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

// explain prompt stuffing here
@Service
public class PolicyOrderSupportService {

    private final ChatClient chatClient;

    @Value("classpath:prompt/orderPolicySystemPrompt.st")
     private Resource systemPromptTemplate;

    @Value("classpath:prompt/orderSupportTemplate.st")
    private Resource orderSupportTemplate;



    public PolicyOrderSupportService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }


    public String getOrderSupportResponse(String customerName, String customerMessage, String orderId) {
        return chatClient.prompt()
                .system(systemPromptTemplate)
                .user(promptTemplateSpec -> promptTemplateSpec.text(orderSupportTemplate)
                        .param("customerName", customerName)
                        .param("orderId", orderId)
                        .param("customerMessage", customerMessage))
                .call()
                .content();
    }
}
