package com.spring.ai.firstProject.service;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.JsonReader;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DataLoaderImpl implements DataLoader{

    @Value("classpath: sample_data.json")
    private Resource jsonResource;

    @Override
    public List<Document> loadDocumentFromJson() {
        System.out.println("Started Loading Json");

        var jsonReader = new JsonReader(jsonResource);
        var listDoc=jsonReader.read();
        return listDoc;
    }










    @Override
    public List<Document> loadDocumentFromPdf() {
        return List.of();
    }
}
