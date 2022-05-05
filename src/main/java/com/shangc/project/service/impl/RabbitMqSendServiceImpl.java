package com.shangc.project.service.impl;

import com.shangc.project.service.RabbitMqSendService;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class RabbitMqSendServiceImpl implements RabbitMqSendService {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @Override
    public void send() {
        try {
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_TOPIC","TEMP_BINDING_TOPIC_TEST_ONE","TEMP_BINDING_TOPIC_TEST_ONE测试mq!!!",new CorrelationData());
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_FANOUT","TEMP_BINDING_FANOUT","TEMP_BINDING_FANOUT测试mq!!!",new CorrelationData());
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_DIRECT","TEMP_BINDING_DIRECT","TEMP_BINDING_DIRECT测试mq!!!",new CorrelationData());
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_TOPIC","DURABLE_BINDING_TOPIC_TEST_ONE","DURABLE_BINDING_TOPIC_TEST_ONE测试mq!!!",new CorrelationData());
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_FANOUT","DURABLE_BINDING_FANOUT","DURABLE_BINDING_FANOUT测试mq!!!",new CorrelationData());
            rabbitTemplate.convertAndSend("TEST_EXCHANGE_DIRECT","DURABLE_BINDING_DIRECT","DURABLE_BINDING_DIRECT测试mq!!!",new CorrelationData());
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}
