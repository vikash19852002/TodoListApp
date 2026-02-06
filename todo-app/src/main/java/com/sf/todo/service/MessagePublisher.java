package com.sf.todo.service;

import com.sf.todo.dto.websocket.TodoEvent;

public interface MessagePublisher {
    void publish(Long listId, TodoEvent message);
}
