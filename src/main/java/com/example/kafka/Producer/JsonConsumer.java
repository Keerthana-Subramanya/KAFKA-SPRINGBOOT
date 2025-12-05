package com.example.kafka.Producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.kafka.jsonObject.User;

@Service
public class JsonConsumer {
	@Value("${spring.kafka.topic-json.name}")
	private String topicName;
	private static final Logger LOGGER=LoggerFactory.getLogger(JsonConsumer.class);
	
@KafkaListener(topics = "${spring.kafka.topic-json.name}")
	public void consume(User data)
	{
	LOGGER.info(data.toString());
	}
}
