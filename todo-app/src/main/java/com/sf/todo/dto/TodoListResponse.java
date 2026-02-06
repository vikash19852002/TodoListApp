package com.sf.todo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class TodoListResponse {

    private Long listId;
    private String listName;
    private String userName;
    private Long userId;
    private String permission;
    private List<TodoItemResponse> todoItems;
    private LocalDateTime createdAt;

}
