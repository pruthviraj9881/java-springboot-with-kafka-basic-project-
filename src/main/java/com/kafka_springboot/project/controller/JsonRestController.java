package com.kafka_springboot.project.controller;

import com.kafka_springboot.project.entity.User;
import com.kafka_springboot.project.producer.KafkaJsonProducer;
import com.kafka_springboot.project.producer.KafkaProducer;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/kafka")
public class JsonRestController {
    private final KafkaJsonProducer kafkaProducer;
    public JsonRestController(KafkaJsonProducer kafkaProducer) {
        this.kafkaProducer = kafkaProducer;
    }
    @PostMapping("/publishJson")
    public ResponseEntity<String>publishJson(@RequestBody User user){
        kafkaProducer.sendMessage(user);
            return ResponseEntity.ok("message sent to topic");
    }
}
