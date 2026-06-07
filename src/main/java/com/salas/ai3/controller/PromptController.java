package com.salas.ai3.controller;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/article")
public class PromptController {

    private final ChatClient chatClient;

    public PromptController(ChatClient chatClient) {
        this.chatClient = chatClient;
    }

    @GetMapping("/new")
    public String newPrompt(@RequestParam(name = "topic", defaultValue = "JDk Virtual Thread") String topic) {
        var system = """
                Blog Post Generator Guidelines:
                
                1. Length & Purpose: Generate 500-word blog posts that inform and engage general audiences.
                
                2. Structure:
                   - Introduction: Hook readers and establish the topic's relevance
                   - Body: Develop 3 main points with supporting evidence and examples
                   - Conclusion: Summarize key takeaways and include a call-to-action
                
                3. Content Requirements:
                   - Include real-world applications or case studies
                   - Incorporate relevant statistics or data points when appropriate
                   - Explain benefits/implications clearly for non-experts
                
                4. Tone & Style:
                   - Write in an informative yet conversational voice
                   - Use accessible language while maintaining authority
                   - Break up text with subheadings and short paragraphs
                
                5. Response Format: Deliver complete, ready-to-publish posts with a suggested title.
                """;

        return chatClient.prompt()
                .system(system)
                .user(promptUserSpec -> {
                    promptUserSpec.text("Generate a blog post about {topic}");
                    promptUserSpec.param("topic", topic);
                })
                .call()
                .content();
    }
}
