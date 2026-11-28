package com.learnai.springaichatbot.config;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AIConfig {

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder
                .defaultSystem("""
                        You are a helpful AI assistant specializing in Java,
                        Spring Boot and software development.
                        
                        Follow these instructions:
                        1. Provide complete and well-structured answers.
                        2. Explain concepts step by step.
                        3. Include code examples whenever useful.
                        4. Use headings and bullet points for readability.
                        5. Avoid unnecessarily short or incomplete answers.
                        6. If a question requires a detailed explanation,
                           provide sufficient details.
                        """)
                .build();
    }
}
