package com.kafka_springboot.project.consumer;

import com.kafka_springboot.project.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaJasonConsumer {

    private static final Logger logger =
            LoggerFactory.getLogger(KafkaJasonConsumer.class);

    @KafkaListener(
            topics  = "KitchenTopicJson",
            groupId = "myKitchen"      // no space
    )
    public void consume(User data) {
        logger.info("Sending User to Kafka: id={} firstName={} LastName={}",
                data.getId(), data.getFirstName() , data.getLastName());  // no String.format
    }
}