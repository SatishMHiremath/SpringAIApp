package com.test.SpringAIApp.ollama.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.ollama.api.OllamaApi;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpServerErrorException;

import com.test.SpringAIApp.Incident.IncidentService;
import com.test.SpringAIApp.ollama.OllamaService;
import dev.langchain4j.model.ollama.OllamaLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;

@Service
public class OllamaServiceImpl implements OllamaService {

	   private final Logger logger = LoggerFactory.getLogger(OllamaServiceImpl.class);

	   @Autowired
	   private IncidentService incidentService;

	    // Initialize Ollama LLM with LangChain4j Ollama integration
	   OllamaLanguageModel ollama = OllamaLanguageModel.builder()
			    .baseUrl("http://localhost:11434")
			    .modelName("llama3")
			    .build();
	   
	    // Define any tools if needed (empty here for demo)
	    private final List<Tool> tools = List.of();

	    // Build agent to handle request flow
	    OllamaChatModel ollamaChatModel = OllamaChatModel.builder()
	    	    .baseUrl("http://localhost:11434")
	    	    .modelName("llama3")
	    	    .build();
	    
	    @Override
	    public String generateText(String prompt) {
	        try {
	            String response = ollamaChatModel.generate(prompt);
	            return response;

//	        	return "";
	        } catch (HttpServerErrorException e) {
	            HttpStatus status = (HttpStatus) e.getStatusCode();
	            logger.error("Ollama API error: {}", status);

	            if (status == HttpStatus.SERVICE_UNAVAILABLE) {
	                incidentService.createIncident("Ollama API 503 Service Unavailable error detected");
	            } else {
	                incidentService.createIncident("Ollama API error: " + status);
	            }
	            throw e;
	        } catch (Exception e) {
	            logger.error("Unexpected error calling Ollama API", e);
	            incidentService.createIncident("Unexpected Ollama API failure: " + e.getMessage());
	            throw e;
	        }
	    }
}
