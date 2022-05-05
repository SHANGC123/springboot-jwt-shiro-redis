package com.shangc.framwork.rabbitConfig;


import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMqConfig {

    @Autowired
    private RabbitCofirmCallBack rabbitCofirmCallBack;

    @Autowired
    private RabbitReturnCallBack rabbitReturnCallBack;


    @Bean
    public RabbitTemplate template(ConnectionFactory connectionFactory){
        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
        // 设置开启Mandatory，才能触发回调函数，无论消息推送结果怎么样都强制调用回调函数
        rabbitTemplate.setMandatory(true);
        rabbitTemplate.setConfirmCallback(rabbitCofirmCallBack);
        rabbitTemplate.setReturnsCallback(rabbitReturnCallBack);
        return rabbitTemplate;
    }


    /**
     * 持久化队列
     * @return
     */
    @Bean("createQueueDurable")
    public Queue createQueueDurable(){
        return new Queue("TEST_QUEUE_ONE");
    }


    /**
     * 临时队列
     * @return
     */
    @Bean("createQueueTemp")
    public Queue createQueueTemp(){
        return new Queue("TEST_QUEUE_TWO",false,false,true);
    }


    /**
     * 创建交换机 topic
     * @return
     */
    @Bean("topicExchange")
    public TopicExchange topicExchange(){
        return new TopicExchange("TEST_EXCHANGE_TOPIC");
    }

    /**
     * 创建交换机 fanout
     * @return
     */
    @Bean("fanoutExchange")
    public FanoutExchange fanoutExchange(){
        return new FanoutExchange("TEST_EXCHANGE_FANOUT");
    }

    /**
     * 创建交换机 direct
     * @return
     */
    @Bean("directExchange")
    public DirectExchange directExchange(){
        return new DirectExchange("TEST_EXCHANGE_DIRECT");
    }


    /**
     * 临时绑定
     * @param queue
     * @param exchange
     */
    @Bean
    public Binding bindTempTopic(@Qualifier("createQueueTemp")Queue queue,@Qualifier("topicExchange")TopicExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with("TEMP_BINDING_TOPIC_#");
    }

    @Bean
    public Binding bindTempFanout(@Qualifier("createQueueTemp")Queue queue,@Qualifier("fanoutExchange")FanoutExchange exchange){
        return BindingBuilder.bind(queue).to(exchange);
    }

    @Bean
    public Binding bindTempDirect(@Qualifier("createQueueTemp")Queue queue,@Qualifier("directExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with("TEMP_BINDING_DIRECT");
    }


    /**
     * 永久绑定
     * @param queue
     * @param exchange
     */
    @Bean
    public Binding bindDurableTopic(@Qualifier("createQueueDurable")Queue queue, @Qualifier("topicExchange") TopicExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with("DURABLE_BINDING_TOPIC_#");
    }

    @Bean
    public Binding bindDurableFanout(@Qualifier("createQueueDurable")Queue queue,@Qualifier("fanoutExchange")FanoutExchange exchange){
        return BindingBuilder.bind(queue).to(exchange);
    }

    @Bean
    public Binding bindDurableDirect(@Qualifier("createQueueDurable")Queue queue,@Qualifier("directExchange")DirectExchange exchange){
        return BindingBuilder.bind(queue).to(exchange).with("DURABLE_BINDING_DIRECT");
    }




}
