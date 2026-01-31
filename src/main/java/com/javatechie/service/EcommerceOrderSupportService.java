package com.javatechie.service;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

@Service
public class EcommerceOrderSupportService {

    private final ChatClient chatClient;

//    private final String OrderSupportTemplate = """
//            A customer named {customerName} contacted support regarding Order ID {orderId}.
//
//            Customer Message:
//            "{customerMessage}"
//
//            Your task:
//            - Understand the customer's issue clearly.
//            - Apologize if there is any inconvenience.
//            - Provide a helpful next step or resolution.
//            - Maintain a professional and polite tone.
//            - Do NOT include subject line or signature.
//        """;
    @Value("classpath:prompt/orderSupportTemplate.st")
     Resource OrderSupportTemplate;

    public EcommerceOrderSupportService(ChatClient.Builder chatClient) {
        this.chatClient = chatClient.build();
    }


    public String getOrderSupportResponse(String customerName, String customerMessage, String orderId) {

        String systemPromptTemplate = """
                    You are a professional e-commerce customer support assistant.
                    Your goal is to write clear, empathetic, and solution-oriented email responses.
                    Never blame the customer or the company.
                    Keep the response concise and friendly.
                    Use the provided customer information and order details to generate accurate responses.
                """;
        return chatClient.prompt()
                .system(systemPromptTemplate)
                .user(promptTemplateSpec -> promptTemplateSpec.text(OrderSupportTemplate)
                        .param("customerName", customerName)
                        .param("orderId", orderId)
                        .param("customerMessage", customerMessage))
                .call()
                .content();
    }
}
