package com.sf.todo.service;

import com.sf.todo.dto.TodoItemResponse;
import com.sf.todo.dto.websocket.TodoEvent;
import com.sf.todo.entity.Users;
import com.sf.todo.repository.UserRepository;
import com.sf.todo.service.redis.RedisMessagePublisher;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class RedisMessageService {

    private final RedisMessagePublisher redisMessagePublisher;
    private final Logger logger = LoggerFactory.getLogger(RedisMessageService.class);

    @Async
    public void publishTodoItem(TodoEvent todoEvent) {
        logger.info("Publishing message to Redis for TodoItem id: {}", todoEvent.getTodoItemId());
        redisMessagePublisher.publish(todoEvent.getTodoListId(), todoEvent);
    }
}
