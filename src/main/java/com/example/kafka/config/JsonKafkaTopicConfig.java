package com.example.kafka.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class JsonKafkaTopicConfig {
	
	@Value("${spring.kafka.topic-json.name}")
	private String topicName;
@Bean
	public NewTopic geTopic()
	{
		return TopicBuilder.name(topicName).build();
	}
	
	
}
