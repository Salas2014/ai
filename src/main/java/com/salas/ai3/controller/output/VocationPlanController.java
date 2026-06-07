package com.salas.ai3.controller.output;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/vocation")
public class VocationPlanController {

    private final ChatClient chatClient;

    public VocationPlanController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/unstructured")
    public String unstructuredPlan() {
        return chatClient.prompt()
                .user("""
                            I want to plan trip on Hawaii.Give me a list of thing to do.
                        """)
                .call()
                .content();
    }

    @GetMapping("/structured")
    public Itinerary structuredPlan(@RequestParam(name = "destination", defaultValue = "Hawaii") String destination) {
        return chatClient.prompt()
                .user(promptUserSpec -> {
                    promptUserSpec.text("I want to plan trip on {destination}.Give me a list of thing to do. ");
                    promptUserSpec.param("destination", destination);
                })
                .call()
                .entity(Itinerary.class);
    }

}
