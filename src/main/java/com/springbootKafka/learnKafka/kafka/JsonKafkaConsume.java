package com.springbootKafka.learnKafka.kafka;

import com.springbootKafka.learnKafka.payload.User;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;


@Service
public class JsonKafkaConsume {

    public static final Logger LOGGER = LoggerFactory.getLogger(JsonKafkaConsume.class);

    @KafkaListener(topics = "javaguides_json", groupId = "myGroup")
    public void consume(User user){

        LOGGER.info(String.format("Json message received -> %s", user.toString()));


    }

}
