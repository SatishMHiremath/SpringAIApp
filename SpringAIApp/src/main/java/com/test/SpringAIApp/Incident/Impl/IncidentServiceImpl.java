package com.test.SpringAIApp.Incident.Impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.test.SpringAIApp.Incident.IncidentService;

@Service
public class IncidentServiceImpl implements IncidentService{

	private static final Logger logger = LoggerFactory.getLogger(IncidentServiceImpl.class);

	private final JavaMailSender mailSender;

	public IncidentServiceImpl(JavaMailSender javaMailSender) {
		this.mailSender = javaMailSender;
	}

	@Override
	public void createIncident(String message) {
		logger.error("Creating incident: {}", message);

		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo("incident-team@example.com");
		mailMessage.setSubject("Ollama API Incident Alert");
		mailMessage.setText(message);

		try {
			mailSender.send(mailMessage);
			logger.info("Incident alert email sent successfully.");
		} catch (Exception e) {
			logger.error("Failed to send incident email", e);
		}	}

}
