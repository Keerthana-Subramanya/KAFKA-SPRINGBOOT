package com.example.kafka.Producer;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import com.example.kafka.jsonObject.User;

@Service
public class JsonProducer {
	@Value("${spring.kafka.topic-json.name}")
	private String topicName;
	private KafkaTemplate<String, User> kafkaTemplate;

	public JsonProducer(KafkaTemplate<String, User> kafkaTemplate) {
		
		this.kafkaTemplate = kafkaTemplate;
	}
	
	
	public void sendMessage(User data) {
		
		Message<User> message=MessageBuilder.withPayload(data)
				.setHeader(KafkaHeaders.TOPIC, topicName).build();
		
		kafkaTemplate.send(message);
	
}
}