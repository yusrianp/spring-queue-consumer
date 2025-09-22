package com.example.demo.controller;

import java.util.HashMap;

import org.apache.activemq.command.ActiveMQMapMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.process.InsertEmployee;

import jakarta.jms.JMSException;
import jakarta.jms.Message;
import jakarta.servlet.http.HttpServletRequest;

@RestController
public class DemoController {
	
	@Autowired
	InsertEmployee insertEmployee;
	
	@JmsListener(destination = "${queue.insert}")
	public void receiveMessage(Message message) throws JMSException {
		
		ActiveMQMapMessage objectMessage = (ActiveMQMapMessage) message;
		HashMap<String, Object> result = (HashMap<String, Object>) objectMessage.getContentMap();
		
		System.out.println("request : "+result);
		
	}
	
	

}
