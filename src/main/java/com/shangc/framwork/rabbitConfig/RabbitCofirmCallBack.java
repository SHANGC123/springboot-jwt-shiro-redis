package com.shangc.framwork.rabbitConfig;

import org.springframework.amqp.rabbit.connection.CorrelationData;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * 生产者消息发送成功回调
 */
@Component
public class RabbitCofirmCallBack implements RabbitTemplate.ConfirmCallback {
    @Override
    public void confirm(CorrelationData correlationData, boolean b, String s) {
        //需要发送端出入CorrelationData对象否则correlationData将会出现空指针异常
        System.out.println(correlationData.getId()+b+","+s);
    }
}
