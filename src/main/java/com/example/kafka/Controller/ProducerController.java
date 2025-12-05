package com.example.kafka.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafka.Producer.KafkaProducer;

@RestController
public class ProducerController {
	
	private KafkaProducer kafkaProducer;

	public ProducerController(KafkaProducer kafkaProducer) {
		
		this.kafkaProducer = kafkaProducer;
	}
	@GetMapping("/publish")
	public ResponseEntity<String> publish(@RequestParam String message)
	{
		 kafkaProducer.sendMessage(message);
		return ResponseEntity.ok("message sent");
	}
	

}
