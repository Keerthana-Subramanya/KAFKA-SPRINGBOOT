package com.example.kafka.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.kafka.Producer.JsonProducer;
import com.example.kafka.jsonObject.User;

@RestController
public class JsonController {

	private JsonProducer jsonProducer;
	
	
	public JsonController(JsonProducer jsonProducer) {
		super();
		this.jsonProducer = jsonProducer;
	}


	@PostMapping("/send")
	public ResponseEntity<String> create(@RequestBody User data)
	{
		
		jsonProducer.sendMessage(data);
		return ResponseEntity.ok("done");
		
	}
	
	
	
	
}
