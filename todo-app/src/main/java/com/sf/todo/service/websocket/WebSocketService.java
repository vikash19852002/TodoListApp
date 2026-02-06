package com.sf.todo.service.websocket;

import com.sf.todo.dto.websocket.TodoEvent;
import com.sf.todo.dto.websocket.UserSubscription;
import com.sf.todo.service.redis.RedisMessagePublisher;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WebSocketService {

    private final RedisMessagePublisher redisMessagePublisher;
    private final SimpMessagingTemplate simpMessagingTemplate;
    private final String TOPIC = "/topic/list/";

    Logger logger = LoggerFactory.getLogger(WebSocketService.class);

    public void publishMessage(TodoEvent todoEvent) {
        Long listId = todoEvent.getTodoListId();
        if (logger.isDebugEnabled()) {
            logger.debug("Got message to publish to Websocket {}", todoEvent);
        }
        simpMessagingTemplate.convertAndSend(TOPIC + listId, todoEvent);
    }

    public void subscribeTopic(UserSubscription userSubscription) {
        if (logger.isDebugEnabled()) {
            logger.debug("User subscribed for the list Id: {}", userSubscription);
        }
        TodoEvent todoEvent = TodoEvent.builder()
                .eventType("USER_ADDED")
                .todoListId(userSubscription.getListId())
                .userId(userSubscription.getUserId())
                .userName(userSubscription.getUserName())
                .build();
        simpMessagingTemplate.convertAndSend(TOPIC + userSubscription.getListId(), todoEvent);
    }

}
