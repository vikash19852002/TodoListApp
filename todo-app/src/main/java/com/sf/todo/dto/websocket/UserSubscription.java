package com.sf.todo.dto.websocket;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class UserSubscription {

    private Long listId;
    private Long userId;
    private String userName;
}
