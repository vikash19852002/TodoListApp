package com.sf.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoItemListRequest {

    @NotNull(message = "Todo List id is required")
    private Long listId;
    @NotNull(message = "User name is required")
    private String userName;
    private String filterStatus;
}
