package com.spring.ai.firstProject.service;

import java.util.List;

public interface ChatService {

//    String chat(String query);
//
//    public String chatTemplate();

    String getResponse(String userQuery);

    void saveData(List<String> list);
}
