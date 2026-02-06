package com.sf.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoListCreateRequest {

    @NotNull(message = "List name is required")
    private String listName;
    @NotNull(message = "Username is required")
    private String userName;

}
