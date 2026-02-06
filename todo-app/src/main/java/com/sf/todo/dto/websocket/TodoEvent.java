package com.sf.todo.dto.websocket;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class TodoEvent {

    private Long userId;
    private String userName;
    private String todoListName;
    private Long todoListId;
    private String eventType;
    private Long todoItemId;
    private Object data;
    private String status;
    private Integer priority;
    private Date dueDate;
    private String createdBy;
}
