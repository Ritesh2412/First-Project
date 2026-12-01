package com.spring.ai.firstProject.controllers;


import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {

    private ChatClient genAiChatClient;
    private ChatClient openAiChatClient;
    private ChatClient ollamaChatClient;

    public ChatController(@Qualifier("genAiChatClient") ChatClient genAiChatClient,@Qualifier("openAiChatClient") ChatClient openAiChatClient,@Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
        this.genAiChatClient = genAiChatClient;
        this.openAiChatClient = openAiChatClient;
        this.ollamaChatClient = ollamaChatClient;
    }

    //    public ChatController(GoogleGenAiChatModel genAiChatClient, OpenAiChatModel openAiChatClient, OllamaChatModel ollamaChatClient){
//
//        this.genAiChatClient= ChatClient.builder(genAiChatClient).build();
//        this.openAiChatClient= ChatClient.builder(openAiChatClient).build();
//        this.ollamaChatClient= ChatClient.builder(ollamaChatClient).build();
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q){
        var resultResponse = this.genAiChatClient
                .prompt(q)
                .call()
                .content();
        return ResponseEntity.ok(resultResponse);
    }
}
