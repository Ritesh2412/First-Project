package com.spring.ai.firstProject.config;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiConfig {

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
