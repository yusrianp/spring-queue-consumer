package com.example.demo.process;

import java.util.HashMap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class InsertEmployee {
	
	@Autowired
	JmsTemplate jmsTemplate;
	
	@Autowired
	private Environment env;
	
	public HashMap<String, Object> insert(HashMap<String, Object> param){
		
		HashMap<String, Object> response = new HashMap<>();
		
		try {
			
		    jmsTemplate.convertAndSend(env.getProperty("queue.insert"), param);
		    
			response.put("RC", "00");
			response.put("RD", "SUCCESS");
			
		} catch (Exception e) {
			e.printStackTrace();
			response.put("RC", "01");
			response.put("RD", "FAILED");
		}
		
		return response ; 
		
	}

}
