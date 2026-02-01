package com.ironlady.service;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	    public String getReply(String message)
	    {

	        message = message.toLowerCase();

	        if (message.contains("iron lady")) {
	            return "Iron Lady empowers women through skill-based learning and career growth programs.";
	        } else if (message.contains("program")) {
	            return "Iron Lady offers professional and technology-focused programs for women.";
	        } else if (message.contains("enroll") || message.contains("join")) {
	            return "You can enroll through the Iron Lady website by selecting a program and registering.";
	        } else {
	            return "I can help you understand Iron Lady programs, enrollment, and support.";
	        }
	    }
}
