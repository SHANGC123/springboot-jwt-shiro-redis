package com.shangc.framwork.redisConfig;

import org.springframework.data.redis.listener.ChannelTopic;

public class RedisTopic extends ChannelTopic {

    public RedisTopic(String name) {
        super(name);
    }

    @Override
    public String getTopic() {
        return super.getTopic();
    }
}
