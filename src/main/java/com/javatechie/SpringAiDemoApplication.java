package com.javatechie;

import com.javatechie.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@SpringBootApplication
@RestController
@RequestMapping("/api")
public class SpringAiDemoApplication {

    @Autowired
    private ChatService chatService;


    @GetMapping("/ask")
    public String askAI(@RequestParam String question) {
        return chatService.askQuestion(question);
    }

    @GetMapping("/ask-stream")
    public Flux<String> askAIStream(@RequestParam String question) {
        return chatService.askQuestionStream(question);
    }


    public static void main(String[] args) {
        SpringApplication.run(SpringAiDemoApplication.class, args);
    }

}
