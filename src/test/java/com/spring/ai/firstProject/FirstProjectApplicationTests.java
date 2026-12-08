package com.spring.ai.firstProject;

import com.spring.ai.firstProject.service.ChatService;
import com.spring.ai.firstProject.service.DataLoader;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class FirstProjectApplicationTests {

	@Test
	void contextLoads() {
	}

//	@Autowired
//	private DataLoader dataLoader;
//
//	@Test
//	void testDataLoader(){
//		var documents = dataLoader.loadDocumentFromJson();
//		System.out.println(documents.size());
//	}

}
