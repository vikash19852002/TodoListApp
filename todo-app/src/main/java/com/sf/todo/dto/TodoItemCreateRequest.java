package com.sf.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class TodoItemCreateRequest {

    @NotNull(message = "Todo List id is required")
    private Long listId;
    @NotNull(message = "Username is required")
    private String userName;
    @NotNull(message = "Content is required")
    private String content;
    private Integer priority;
    private String status;
    private Date dueDate;

}
