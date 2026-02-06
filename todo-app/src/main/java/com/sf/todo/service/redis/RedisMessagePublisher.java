package com.sf.todo.service.redis;

import com.sf.todo.dto.websocket.TodoEvent;
import com.sf.todo.service.MessagePublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RedisMessagePublisher implements MessagePublisher {

    private final RedisTemplate<String, Object> redisTemplate;
    private final String CHANNEL_NAME = "LIST::";

    public void publish(Long listId, TodoEvent message) {
        String topicName = CHANNEL_NAME + listId;
        redisTemplate.convertAndSend(topicName, message);
    }
}