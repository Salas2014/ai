package com.salas.ai3.configuration;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class ClientChatConfiguration {

    @Bean
    public ChatClient openAiClientBean(OpenAiChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }

    @Bean
    @Primary
    public ChatClient googleGenAiClientBean(GoogleGenAiChatModel chatModel) {
        return ChatClient.builder(chatModel).build();
    }
}
