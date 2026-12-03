package com.spring.ai.firstProject.service;


import com.google.genai.Chat;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService{

    private ChatClient chatClient;

    public ChatServiceImpl(ChatClient.Builder builder){
        this.chatClient=builder.build();
    }
    @Override
    public String chat(String query) {

//        String prompt= "Tell me about Virat Kohli?";

        //call the llm for response
//        String content = chatClient
//                .prompt()
//                .user(prompt)
//                .system("As an expert in cricket")
//                .call()
//                .content();

//        String prompt= "Tell me about Virat Kohli?";


//        Prompt prompt1= new Prompt(query, GoogleGenAiChatOptions.builder()
//                .model("gemini-3.8-flash")
//                .temperature(0.3)
//                .maxTokens(100)
//                .build());


        Prompt prompt = new Prompt(query);
        //Modify this prompt and extra things to prompt make it more interactive

        String queryStr="As an expert in coding and programming. Always write progra in java. Now reply for this question:{query}";


        var tutorials = chatClient
                .prompt()
                .user(u->u.text(queryStr).param("query",query))
                .call()
                .content();

        return tutorials;
    }


    public String  chatTemplate(){

        //1st step
//        PromptTemplate strTemplate= PromptTemplate.builder().template("What is {techName}? tell me example of {example}").build();
//
//        //render the template
//        String rendererMessage = strTemplate.render(Map.of(
//                "techName", "Spring",
//                "example", "Spring Boot"
//        ));
//
//        Prompt prompt = new Prompt(rendererMessage);
//
//        var content = this.chatClient
//                .prompt(prompt)
//                .call()
//                .content();
//
//        return content;

//        -------------------------------------------------

        //Role based Template

//        var systemPromptTemplate= SystemPromptTemplate.builder()
//                .template("You are a helpful coding assistant. You are an expert in coding.")
//                .build();
//
//        var systemMessage= systemPromptTemplate.createMessage();
//
//        var userPromptTemplate= PromptTemplate.builder()
//                .template("What is {techName}? tell me example of {example}").build();
//
//        var userMessage= userPromptTemplate.createMessage(Map.of(
//                "techName", "Spring",
//               "example", "Spring Boot"
//        ));
//
//        Prompt prompt = new Prompt(systemMessage,userMessage);
//        var content = this.chatClient.prompt(prompt).call().content();
//
//        return content;
//
//        --------------------------------------------------------------

        // Chat Client Fluent API
        return this.chatClient
                .prompt()
                .system(system->system.text("coding assistant"))
                .user(user->user.text("What is {techName}? tell me example of {example}")
                        .param("techName","Spring")
                        .param("example","Spring Boot"))
                .call()
                .content();
    }
}
