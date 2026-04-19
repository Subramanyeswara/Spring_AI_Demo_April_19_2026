package com.example.SpringAIDemo.service;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.openai.OpenAiChatOptions;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

	//ChatModel chatModel;

	/*
	 * public ChatService(ChatModel chatModel) { this.chatModel = chatModel;
	 * 
	 * }
	 */
//old code
	public String askAI(String prompt) {
		ChatResponse response = chatModel
				.call(new Prompt(prompt, OpenAiChatOptions.builder().model("gpt-4o").maxTokens(150).build()));
		System.out.println(response);

		return response.getResult().getOutput().getText();

	}
	
	
	
	private final ChatModel chatModel;

	public ChatService(ChatModel chatModel) {
		this.chatModel = chatModel;
	}
//new version
	public String getChatResponse(String prompt) {

		OpenAiChatOptions options = OpenAiChatOptions.builder()
				.model("gpt-5.1")
				//.maxTokens(500)//max_completion_tokens
				.maxCompletionTokens(1000)
				.temperature(0.7)
				.build();

		ChatResponse response = chatModel.call(new Prompt(prompt, options));

		return response.getResult().getOutput().getText();
	}
}


