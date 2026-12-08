package com.spring.ai.firstProject.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;

import java.util.List;

public class DataTransformerImpl implements DataTransformer{

    @Override
    public List<Document> transform(List<Document> document) {
        TokenTextSplitter splitter = TokenTextSplitter.builder().build();
        return splitter.transform(document);
    }
}
