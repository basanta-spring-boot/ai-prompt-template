package com.javatechie.controller;

import com.javatechie.service.EcommerceOrderSupportService;
import com.javatechie.service.PolicyOrderSupportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/customer-support")
public class OrderSupportController {


    private final EcommerceOrderSupportService orderSupportService;

    private final PolicyOrderSupportService policyOrderSupportService;

    public OrderSupportController(EcommerceOrderSupportService orderSupportService,
                                  PolicyOrderSupportService policyOrderSupportService) {
        this.orderSupportService = orderSupportService;
        this.policyOrderSupportService = policyOrderSupportService;
    }

    @GetMapping("/ask")
    public String getSupportResponse(@RequestParam String customerName,
                                     @RequestParam String customerMessage,
                                     @RequestParam String orderId) {
        return orderSupportService.getOrderSupportResponse(customerName, customerMessage, orderId);
    }

    @GetMapping("/ask/assistant")
    public String talkToSupportAssistant(@RequestParam String customerName,
                                     @RequestParam String customerMessage,
                                     @RequestParam String orderId) {
        return policyOrderSupportService.getOrderSupportResponse(customerName, customerMessage, orderId);
    }
}
