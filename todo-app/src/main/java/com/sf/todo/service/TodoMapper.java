package com.sf.todo.service;

import com.sf.todo.dto.TodoItemResponse;
import com.sf.todo.entity.TodoItems;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class TodoMapper {

    private final ModelMapper modelMapper;

    public TodoItemResponse convertTodoItemObj(TodoItems todoItems) {
        TodoItemResponse todoItemResponse = modelMapper.map(todoItems, TodoItemResponse.class);
        todoItemResponse.setItemId(todoItems.getTodoItemId());
        todoItemResponse.setDueDate(todoItems.getDuedate());
        todoItemResponse.setCreatedBy(todoItems.getCreatedBy().getUserName());
        todoItemResponse.setUpdatedBy(todoItems.getUpdatedBy() == null ? todoItems.getCreatedBy().getUserName() : todoItems.getUpdatedBy().getUserName());
        return todoItemResponse;
    }


}
