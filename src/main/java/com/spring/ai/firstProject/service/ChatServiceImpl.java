package com.spring.ai.firstProject.service;


import com.google.api.client.util.Value;
import com.google.genai.Chat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.chat.prompt.SystemPromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.google.genai.GoogleGenAiChatOptions;
import org.springframework.ai.rag.advisor.RetrievalAugmentationAdvisor;
import org.springframework.ai.rag.preretrieval.query.transformation.RewriteQueryTransformer;
import org.springframework.ai.rag.retrieval.join.ConcatenationDocumentJoiner;
import org.springframework.ai.rag.retrieval.search.VectorStoreDocumentRetriever;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ChatServiceImpl implements ChatService{

    private Logger logger= LoggerFactory.getLogger(this.getClass());

    private ChatClient chatClient;

    @Value("classpath:/prompts/user-message.st")
    private Resource userMessage;

    @Value("classpath:/prompts/system-message.st")
    private Resource systemMessage;

    private VectorStore vectorStore;

    public ChatServiceImpl(ChatClient chatClient, VectorStore vectorStore){
        this.chatClient=chatClient;
        this.vectorStore=vectorStore;
    }

    @Override
    public void saveData(List<String> list){
        List<Document> documentList = list.stream().map(Document::new).toList();
        this.vectorStore.add(documentList);
    }

    public String getResponse(String userQuery){

        var advisor = RetrievalAugmentationAdvisor.builder()

                //pre-retrieval
                .queryTransformers(
                        RewriteQueryTransformer.builder()
                                .chatClientBuilder(chatClient.mutate().clone())
                                .build()
                )

                //retrieval
                .documentRetriever(
                        VectorStoreDocumentRetriever.builder()
                                .vectorStore(vectorStore)
                                .topK(3)
                                .similarityThreshold(0.3)
                                .build()
                )
                //post-retriever
                .documentJoiner(new ConcatenationDocumentJoiner())
                .build();



        return this.chatClient
                .prompt()
                .advisors(advisor)
                .user(userQuery)
                .call()
                .content();
    }

//    @Override
//    public String chat(String query) {
//
////        String prompt= "Tell me about Virat Kohli?";
//
//        //call the llm for response
////        String content = chatClient
////                .prompt()
////                .user(prompt)
////                .system("As an expert in cricket")
////                .call()
////                .content();
//
////        String prompt= "Tell me about Virat Kohli?";
//
//
////        Prompt prompt1= new Prompt(query, GoogleGenAiChatOptions.builder()
////                .model("gemini-3.8-flash")
////                .temperature(0.3)
////                .maxTokens(100)
////                .build());
//
//
//        Prompt prompt = new Prompt(query);
//        //Modify this prompt and extra things to prompt make it more interactive
//
//        String queryStr="As an expert in coding and programming. Always write progra in java. Now reply for this question:{query}";
//
//
//        var tutorials = chatClient
//                .prompt()
//                .user(u->u.text(queryStr).param("query",query))
//                .call()
//                .content();
//
//        return tutorials;
//    }


//    public String  chatTemplate(){
//
//        //1st step
////        PromptTemplate strTemplate= PromptTemplate.builder().template("What is {techName}? tell me example of {example}").build();
////
////        //render the template
////        String rendererMessage = strTemplate.render(Map.of(
////                "techName", "Spring",
////                "example", "Spring Boot"
////        ));
////
////        Prompt prompt = new Prompt(rendererMessage);
////
////        var content = this.chatClient
////                .prompt(prompt)
////                .call()
////                .content();
////
////        return content;
//
////        -------------------------------------------------
//
//        //Role based Template
//
////        var systemPromptTemplate= SystemPromptTemplate.builder()
////                .template("You are a helpful coding assistant. You are an expert in coding.")
////                .build();
////
////        var systemMessage= systemPromptTemplate.createMessage();
////
////        var userPromptTemplate= PromptTemplate.builder()
////                .template("What is {techName}? tell me example of {example}").build();
////
////        var userMessage= userPromptTemplate.createMessage(Map.of(
////                "techName", "Spring",
////               "example", "Spring Boot"
////        ));
////
////        Prompt prompt = new Prompt(systemMessage,userMessage);
////        var content = this.chatClient.prompt(prompt).call().content();
////
////        return content;
////
////        --------------------------------------------------------------
//
//        // Chat Client Fluent API
////        return this.chatClient
////                .prompt()
////                .system(system->system.text("coding assistant"))
////                .user(user->user.text("What is {techName}? tell me example of {example}")
////                        .param("techName","Spring")
////                        .param("example","Spring Boot "))
////                .call()
////                .content();
//    }
}
