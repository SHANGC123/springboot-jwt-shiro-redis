package com.shangc.framwork.redisConfig;

import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.listener.ChannelTopic;


/**
 * 扩展监听将listener和topic绑定
 */
public interface RedisMessageListener extends MessageListener {

    ChannelTopic getTopic();

}
