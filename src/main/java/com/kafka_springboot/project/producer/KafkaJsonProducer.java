package com.kafka_springboot.project.producer;

import com.kafka_springboot.project.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.stereotype.Service;

import java.lang.reflect.Member;

@Service
public class KafkaJsonProducer {
private static final Logger logger= LoggerFactory.getLogger(KafkaJsonProducer.class);
private  final KafkaTemplate<String,User>kafkaTemplate;
    public KafkaJsonProducer(KafkaTemplate<String, User> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }
    public  void sendMessage(User data){
        // ✅ log before sending
        logger.info("Sending User to Kafka: id={} firstName={} LastName={}",
                data.getId(), data.getFirstName() , data.getLastName());
        Message<User> message = MessageBuilder.withPayload(data).
                setHeader(KafkaHeaders.TOPIC,"KitchenTopicJson")
                .build();
    kafkaTemplate.send(message);

    }
}
