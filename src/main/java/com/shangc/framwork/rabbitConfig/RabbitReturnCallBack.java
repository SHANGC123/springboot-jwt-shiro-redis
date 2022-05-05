package com.shangc.framwork.rabbitConfig;

import org.springframework.amqp.core.ReturnedMessage;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;


/**
 * 生产者消息发送失败回调
 */
@Component
public class RabbitReturnCallBack implements RabbitTemplate.ReturnsCallback {

    @Override
    public void returnedMessage(ReturnedMessage returnedMessage) {
        System.out.println(returnedMessage.getExchange()+","+returnedMessage.getMessage().getBody().toString()+","
                +returnedMessage.getReplyCode()+","+returnedMessage.getReplyText()+","+returnedMessage.getRoutingKey());
    }
}
