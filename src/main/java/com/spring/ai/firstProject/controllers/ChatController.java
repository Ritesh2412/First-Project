package com.spring.ai.firstProject.controllers;


import com.spring.ai.firstProject.service.ChatService;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.google.genai.GoogleGenAiChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping
public class ChatController {


//    private ChatClient chatClient;
    private ChatService chatService;

    public ChatController(ChatService chatService) {
        this.chatService = chatService;
    }
//
//    public ChatController(ChatClient.Builder chatClientBuilder) {
//        this.chatClient = chatClientBuilder.build();
//    }
//    private ChatClient genAiChatClient;
//    private ChatClient openAiChatClient;
//    private ChatClient ollamaChatClient;

//    public ChatController(@Qualifier("genAiChatClient") ChatClient genAiChatClient,@Qualifier("openAiChatClient") ChatClient openAiChatClient,@Qualifier("ollamaChatClient") ChatClient ollamaChatClient) {
//        this.genAiChatClient = genAiChatClient;
//        this.openAiChatClient = openAiChatClient;
//        this.ollamaChatClient = ollamaChatClient;
//    }

    //    public ChatController(GoogleGenAiChatModel genAiChatClient, OpenAiChatModel openAiChatClient, OllamaChatModel ollamaChatClient){
//
//        this.genAiChatClient= ChatClient.builder(genAiChatClient).build();
//        this.openAiChatClient= ChatClient.builder(openAiChatClient).build();
//        this.ollamaChatClient= ChatClient.builder(ollamaChatClient).build();
//    }

    @GetMapping("/chat")
    public ResponseEntity<String> chat(@RequestParam(value = "q", required = true) String q){
        return ResponseEntity.ok(chatService.chat(q));
    }
}
