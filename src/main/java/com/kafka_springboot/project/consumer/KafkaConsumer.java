package com.kafka_springboot.project.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    private static final Logger logger =
            LoggerFactory.getLogger(KafkaConsumer.class);

    @KafkaListener(
            topics  = "KitchenTopic",
            groupId = "myKitchen"      // no space
    )
    public void consume(String message) {
        logger.info("message received= {}", message);  // no String.format
    }
}