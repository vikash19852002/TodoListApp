package com.sf.todo.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class TodoListCreateResponse {

    private Long listId;
    private String listName;
    private String userName;
    private Long userId;
    private String permission;


}
