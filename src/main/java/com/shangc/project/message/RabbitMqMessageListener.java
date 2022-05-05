package com.shangc.project.message;


import com.rabbitmq.client.Channel;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.connection.PendingConfirm;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class RabbitMqMessageListener {


    @RabbitListener(queues = {"TEST_QUEUE_TWO"})
    public void topicMessageTemp(String content, Message message, Channel channel) throws IOException {
        System.out.println("TEMP_BINDING_TOPIC"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }

    @RabbitListener(queues = {"TEST_QUEUE_TWO"})
    public void fanoutMessageTemp(String content,Message message, Channel channel) throws IOException {
        System.out.println("TEMP_BINDING_FANOUT"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);

    }

    @RabbitListener(queues = {"TEST_QUEUE_TWO"})
    public void directMessageTemp(String content,Message message, Channel channel) throws IOException {
        System.out.println("TEMP_BINDING_DIRECT"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }

    @RabbitListener(queues = {"TEST_QUEUE_ONE"})
    public void topictMessageDurable(String content,Message message, Channel channel) throws IOException {
        System.out.println("DURABLE_BINDING_TOPIC"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }

    @RabbitListener(queues = {"TEST_QUEUE_ONE"})
    public void fanoutMessageDurable(String content,Message message, Channel channel) throws IOException {
        System.out.println("DURABLE_BINDING_FANOUT"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }


    @RabbitListener(queues = "TEST_QUEUE_ONE")
    public void directMessageDurable(String content,Message message, Channel channel) throws IOException {
        System.out.println("DURABLE_BINDING_DIRECT"+content);
        channel.basicAck(message.getMessageProperties().getDeliveryTag(),false);
    }

}
