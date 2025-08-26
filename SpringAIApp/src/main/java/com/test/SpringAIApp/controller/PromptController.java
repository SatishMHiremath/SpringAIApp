package com.test.SpringAIApp.controller;

import java.util.Map;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.ollama.api.OllamaModel;
import org.springframework.ai.ollama.api.OllamaOptions;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.test.SpringAIApp.ollama.OllamaService;

@RestController
public class PromptController {

	@Autowired
	private ChatModel chatModel;

	@Autowired
	private OllamaService ollamaService;

	@GetMapping("/ai")
	public String getPromptResponse(@RequestParam String mesg) {
		return chatModel.call(mesg);
	}

	@GetMapping("/data")
	public String getMessage(@RequestParam String mesg) {
		ChatResponse chatResponse = chatModel.call(new Prompt(mesg, OllamaOptions.builder().model(OllamaModel.LLAMA3_2).temperature(0.4).build()));
		return chatResponse.getResult().getOutput().getText();
	}

	@GetMapping("/api/generate")
	public Map<String, String> generateResponse(@RequestParam String prompt) {
		String response = ollamaService.generateText(prompt);
		return Map.of("response", response);
	}

}
