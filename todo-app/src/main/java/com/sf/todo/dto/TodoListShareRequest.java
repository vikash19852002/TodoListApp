package com.sf.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TodoListShareRequest {

    @NotNull(message = "Username is required")
    private String userName;
    @NotNull(message = "Permission type is required")
    private String permission;

}
