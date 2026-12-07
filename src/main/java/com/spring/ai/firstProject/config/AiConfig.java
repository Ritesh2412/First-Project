package com.spring.ai.firstProject.config;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.SafeGuardAdvisor;
import org.springframework.ai.chat.client.advisor.SimpleLoggerAdvisor;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class AiConfig {

    private Logger logger = LoggerFactory.getLogger(AiConfig.class);

    @Bean
    public ChatClient chatClient(ChatClient.Builder builder){
        return builder
                .defaultAdvisors(new SimpleLoggerAdvisor(), new SafeGuardAdvisor(List.of("games")))
                .defaultOptions(GoogleGenAiChatOptions.builder()
                        .model("gemini-3.8-flash")
                        .temperature(0.3)
                        .maxTokens(100))
                .build();
    }

//    @Bean
//    public ChatClient chatClient(ChatClient.Builder builder){
//        return builder
//                .defaultOptions(GoogleGenAiChatOptions.builder()
//                        .model("gemini-3.8-flash")
//                        .temperature(0.3)
//                        .maxTokens(100)
//                        .build())
//                .build();
//    }

//    @Bean(name = "genAiChatClient")
//    public ChatClient genAiChatClient(GoogleGenAiChatModel chatModel){
//        return ChatClient.builder(chatModel).build();
//    }
//
//    @Bean(name ="openAiChatClient")
//    public ChatClient openAiChatClient(OpenAiChatModel chatModel){
//        return ChatClient.builder(chatModel).build();
//    }
//
//    @Bean(name= "ollamaChatClient")
//    public ChatClient ollamaChatClient(OllamaChatModel chatModel){
//        return ChatClient.builder(chatModel).build();
//    }
}
