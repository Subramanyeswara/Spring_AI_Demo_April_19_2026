package com.example.SpringAIDemo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.SpringAIDemo.service.AudioService;
import com.example.SpringAIDemo.service.ChatService;
import com.example.SpringAIDemo.service.ImageService;

@RestController
public class AIController {
	@Autowired
	ChatService chatService;
	@Autowired
	ImageService imageService;
	@Autowired
	AudioService audioService;
	
	@GetMapping("/hello")
	public String hello() {
		return "Hello from Cloud Platform!";
	}

	@GetMapping("/ask-ai")
	public String askAI(@RequestBody String prompt) {
		return chatService.askAI(prompt);
	}
	//new 5.0 version of chat 
	@GetMapping("/ask-ai-new")
	public String getResponse(@RequestParam String prompt) {
		return chatService.getChatResponse(prompt);
	}

	@GetMapping("/generate-image")
	public String generateImage(@RequestBody String prompt) {
		return imageService.generateImage(prompt);
	}

	@GetMapping("/generate-audio")
	public String generateAudio(@RequestBody String prompt) {
		return audioService.convertTextToSpeech(prompt);
	}
}
