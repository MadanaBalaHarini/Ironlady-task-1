package com.ironlady.controller;
import com.ironlady.service.ChatService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
public class ChatController {
	
	    private final ChatService chatService;

	    public ChatController(ChatService chatService) {
	        this.chatService = chatService;
	    }

	    @PostMapping("/chat")
	    public String chat(@RequestParam String message) {
	        return chatService.getReply(message);
	    }

}

