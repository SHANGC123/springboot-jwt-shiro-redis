package com.shangc.framwork.redisConfig;


import com.shangc.framwork.util.SpringBeanUtil;
import com.shangc.project.message.RedisMessageListenerOne;
import io.lettuce.core.RedisConnectionStateAdapter;
import org.apache.commons.pool2.impl.GenericObjectPoolConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.connection.RedisStandaloneConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceClientConfiguration;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;
import org.springframework.data.redis.connection.lettuce.LettucePoolingClientConfiguration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.data.redis.listener.Topic;
import org.springframework.data.redis.listener.adapter.MessageListenerAdapter;
import org.springframework.data.redis.serializer.Jackson2JsonRedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.time.Duration;
import java.util.*;

@Configuration
public class RedisConfig {


    @Value("${spring.redis.port}")
    private int port;

    @Value("${spring.redis.host}")
    private String host;

    @Value("${spring.redis.password}")
    private String password;

    @Value("${spring.redis.timeout}")
    private int timeout;

    @Value("${spring.redis.database}")
    private int database;

    @Value("${spring.redis.lettuce.pool.max-active}")
    private int maxActive;

    @Value("${spring.redis.lettuce.pool.max-idle}")
    private int maxIdle;

    @Value("${spring.redis.lettuce.pool.min-idle}")
    private int maxWait;

    @Value("${spring.redis.lettuce.pool.max-wait}")
    private int minIdle;


    /**
     * redis连接配置
     * @return
     */
    @Bean
    public RedisStandaloneConfiguration redisStandaloneConfiguration(){
        RedisStandaloneConfiguration redisStandaloneConfiguration = new RedisStandaloneConfiguration();
        redisStandaloneConfiguration.setDatabase(database);
        redisStandaloneConfiguration.setHostName(host);
        redisStandaloneConfiguration.setPassword(password);
        redisStandaloneConfiguration.setPort(port);
        return redisStandaloneConfiguration;
    }

    /**
     * 数据库连接池配置
     * @return
     */
    @Bean
    public GenericObjectPoolConfig genericObjectPoolConfig(){
        GenericObjectPoolConfig genericObjectPoolConfig = new GenericObjectPoolConfig();
        genericObjectPoolConfig.setMaxIdle(maxIdle);
        genericObjectPoolConfig.setMaxTotal(maxActive);
        genericObjectPoolConfig.setMinIdle(minIdle);
        genericObjectPoolConfig.setMaxWait(Duration.ofMillis(maxWait));
        return genericObjectPoolConfig;
    }

    /**
     * 初始化redis链接
     * @param redisStandaloneConfiguration
     * @param genericObjectPoolConfig
     * @return
     */
    @Bean
    public LettuceConnectionFactory lettuceConnectionFactory(RedisStandaloneConfiguration redisStandaloneConfiguration,
                                                             GenericObjectPoolConfig genericObjectPoolConfig){
        LettuceClientConfiguration clientConfig = LettucePoolingClientConfiguration.builder()
                .poolConfig(genericObjectPoolConfig).build();
        LettuceConnectionFactory factory = new LettuceConnectionFactory(redisStandaloneConfiguration, clientConfig);
        return factory;
    }


    /**
     * redis序列化
     * @param lettuceConnectionFactory
     * @return
     */
    @Bean
    public RedisTemplate<String, Object> redisTemplate(LettuceConnectionFactory lettuceConnectionFactory) {
        RedisTemplate<String, Object> template = new RedisTemplate<>();
        Jackson2JsonRedisSerializer<Object> jackson2JsonRedisSerializer = new Jackson2JsonRedisSerializer<>(Object.class);
        StringRedisSerializer stringRedisSerializer = new StringRedisSerializer();

        template.setConnectionFactory(lettuceConnectionFactory);
        template.setKeySerializer(stringRedisSerializer);
        template.setHashKeySerializer(stringRedisSerializer);
        template.setValueSerializer(jackson2JsonRedisSerializer);
        template.setHashValueSerializer(jackson2JsonRedisSerializer);
        template.afterPropertiesSet();
        return template;
    }

    /**
     * 单个topic监听设置
     * @return
     */
    /*@Bean
    public RedisMessageListenerContainer redisMessageContainer1(){
        RedisMessageListenerContainer redisMessageListenerContainer = new RedisMessageListenerContainer();
        RedisMessageListenerOne beansType = SpringBeanUtil.getBean(RedisMessageListenerOne.class);
        redisMessageListenerContainer.addMessageListener(beansType,new ChannelTopic("TEST_TOPIC_ONE"));
        return redisMessageListenerContainer;
    }*/


    /**
     * 消息监听容器(可以将频道和消息监听器绑定给你)
     * @param lettuceConnectionFactory
     * @return
     */
    @Bean
    public RedisMessageListenerContainer redisMessageContainer(LettuceConnectionFactory lettuceConnectionFactory){
        RedisMessageListenerContainer redisMessageListenerContainer = new RedisMessageListenerContainer();
        Map<String,Object> beansType = SpringBeanUtil.getBeansType(RedisMessageListener.class);
        Map<RedisMessageListener, Collection<? extends Topic>> listeners = new HashMap<>();
        for (Map.Entry m:beansType.entrySet()){
            RedisMessageListener redisMessageListener = (RedisMessageListener)m.getValue();
            if (redisMessageListener instanceof MessageListener){
                listeners.put(redisMessageListener, Arrays.asList(redisMessageListener.getTopic()));
            }
        }

        redisMessageListenerContainer.setConnectionFactory(lettuceConnectionFactory);
        redisMessageListenerContainer.setMessageListeners(listeners);
        redisMessageListenerContainer.afterPropertiesSet();
        return redisMessageListenerContainer;
    }


    /**
     * 监听适配器（可以监听自定义方法）
     * @return
     */
    /*@Bean
    public MessageListenerAdapter messageListenerAdapter(){
        MessageListenerAdapter messageListenerAdapter = new MessageListenerAdapter(new RedisMessageListenerOne(),"methodName");
        return messageListenerAdapter;
    }*/

}
