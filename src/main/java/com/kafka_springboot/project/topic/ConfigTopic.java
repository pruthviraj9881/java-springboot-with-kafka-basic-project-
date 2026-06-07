package com.kafka_springboot.project.topic;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class ConfigTopic {
    @Bean
public NewTopic  kitechenTopic(){

        return TopicBuilder.name("KitchenTopic").partitions(1).build();
}
    public NewTopic  kitechenJsonTopic(){

        return TopicBuilder.name("KitchenTopicJson").partitions(1).build();
    }

}
