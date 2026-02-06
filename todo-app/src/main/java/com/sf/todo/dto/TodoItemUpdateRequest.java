package com.sf.todo.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Date;

@Getter
@Setter
public class TodoItemUpdateRequest {

    private String content;
    private Integer priority;
    private String status;
    private Date dueDate;

}
