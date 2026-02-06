package com.sf.todo.controller.websocket;

import com.sf.todo.dto.websocket.UserSubscription;
import com.sf.todo.service.websocket.WebSocketService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Controller;

/**
 * Websocket related configuration, when user subscribe the list.
 * @author  Vikas Kumar
 */

@Controller
@RequiredArgsConstructor
public class WebSocketController {

    private final WebSocketService webSocketService;
    private final Logger logger = LoggerFactory.getLogger(WebSocketController.class);

    @MessageMapping("/subscribe")
    public void subscribeTopic(@Payload UserSubscription userSubscription) {
        // Add user activity to Redis and publish message to all users.
        webSocketService.subscribeTopic(userSubscription);
        logger.info("*****User subscribed here****");
    }

}
