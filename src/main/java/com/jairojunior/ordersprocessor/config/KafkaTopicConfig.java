package com.jairojunior.ordersprocessor.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
@EnableConfigurationProperties(KafkaTopicsProperties.class)
public class KafkaTopicConfig {

    @Bean
    NewTopic orderCreatedTopic(KafkaTopicsProperties topics) {
        return TopicBuilder.name(topics.orderCreated())
                .partitions(3)
                .replicas(1)
                .build();
    }
}
