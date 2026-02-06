package com.sf.todo.controller;

import com.sf.todo.dto.TodoListCreateRequest;
import com.sf.todo.dto.TodoListResponse;
import com.sf.todo.dto.TodoListShareRequest;
import com.sf.todo.dto.TodoResponse;
import com.sf.todo.service.TodoListService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * This class servers request for Todo List API
 * @author  Vikas Kumar
 */
@RestController
@RequestMapping("todo/api/list/")
public class TodoListController {

    private final TodoListService todoListService;

    public TodoListController(TodoListService todoListService) {
        this.todoListService = todoListService;
    }

    @PostMapping("create")
    public ResponseEntity<TodoListResponse> createTodoList(@Valid @RequestBody TodoListCreateRequest todoListCreateRequest) {
        return ResponseEntity.ok(todoListService.createTodoList(todoListCreateRequest));
    }

    @PostMapping("{listId}/share")
    public ResponseEntity<TodoResponse> shareTodoList(@PathVariable Long listId,
                                                      @RequestParam(value = "user", required = true) String user,
                                                      @Valid @RequestBody TodoListShareRequest todoListShareRequest) {
        return ResponseEntity.ok(todoListService.shareTodoList(listId, user, todoListShareRequest));
    }

    @GetMapping("get-all")
    public ResponseEntity<List<TodoListResponse>> getAllTodoList(@RequestParam(value = "user", required = true) String user) {
        return ResponseEntity.ok(todoListService.getAllTodoList(user));
    }
}
