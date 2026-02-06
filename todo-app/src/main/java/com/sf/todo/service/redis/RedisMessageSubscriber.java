package com.sf.todo.service.redis;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sf.todo.dto.websocket.TodoEvent;
import com.sf.todo.service.websocket.WebSocketService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.connection.Message;
import org.springframework.data.redis.connection.MessageListener;
import org.springframework.data.redis.listener.RedisMessageListenerContainer;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RedisMessageSubscriber implements MessageListener {

    private final ObjectMapper objectMapper;
    private final WebSocketService webSocketService;
    private final RedisMessageListenerContainer redisMessageListenerContainer;
    private final Logger logger = LoggerFactory.getLogger(RedisMessageSubscriber.class);

    @PostConstruct
    public void init() {
        redisMessageListenerContainer.addMessageListener(this,
                new org.springframework.data.redis.listener.PatternTopic("LIST::*"));
    }
    @Override
    public void onMessage(Message message, byte[] bytes) {
        try {
            logger.info("Notification message received: {} for Channel: {} ", message.toString(), new String(bytes));
            // Call websocket here and publish the message according to the channel.
            TodoEvent todoEvent = objectMapper.readValue(new String(message.getBody()), TodoEvent.class);
            webSocketService.publishMessage(todoEvent);
        } catch (Exception e) {
            logger.error("Exception occurred on Message receive", e);
        }
    }
}