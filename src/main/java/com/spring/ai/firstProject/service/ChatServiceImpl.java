package com.spring.ai.firstProject.service;


import com.google.genai.Chat;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.stereotype.Service;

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
}
