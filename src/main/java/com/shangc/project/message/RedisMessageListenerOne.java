package com.shangc.project.message;

import com.shangc.framwork.redisConfig.RedisMessageListener;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Component;

@Component
public class RedisMessageListenerOne implements RedisMessageListener {

    private static final String topic = "TEST_TOPIC_ONE";

    @Override
    public void onMessage(Message message, byte[] pattern) {

    }


    @Override
    public ChannelTopic getTopic() {
        return new ChannelTopic(topic);
    }
}
