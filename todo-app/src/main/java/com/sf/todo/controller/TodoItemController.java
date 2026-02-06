package com.sf.todo.controller;

import com.sf.todo.dto.*;
import com.sf.todo.service.TodoItemService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * This class servers all request for Todo item API
 * @author  Vikas Kumar
 */

@RestController
@RequestMapping("todo/api/")
public class TodoItemController {

    private final TodoItemService todoItemService;

    public TodoItemController(TodoItemService todoItemService) {
        this.todoItemService = todoItemService;
    }

    @PostMapping("item/create")
    public ResponseEntity<TodoItemResponse> createTodoItem(@Valid @RequestBody TodoItemCreateRequest todoItemCreateRequest) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.createTodoItem(todoItemCreateRequest));
    }

    @DeleteMapping("delete/{listId}/item/{itemId}")
    public ResponseEntity<TodoResponse> deleteTodoItem(@PathVariable Long listId,
                                                           @PathVariable Long itemId,
                                                           @RequestParam(value = "user", required = true) String user) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.deleteTodoItem(listId, itemId, user));
    }

    @PutMapping("update/{listId}/item/{itemId}")
    public ResponseEntity<TodoItemResponse> updateTodoItem(@PathVariable Long listId,
                                                       @PathVariable Long itemId,
                                                       @RequestParam(value = "user", required = true) String user,
                                                       @RequestBody TodoItemUpdateRequest todoItemUpdateRequest) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.updateTodoItem(listId, itemId, user, todoItemUpdateRequest));
    }

    @PostMapping("item/get-todo-item")
    public ResponseEntity<List<TodoItemResponse>> getAllTodoItemByList(@Valid @RequestBody TodoItemListRequest todoItemListRequest) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.getAllTodoItemList(todoItemListRequest));
    }


    @PostMapping("item/filter-item")
    public ResponseEntity<List<TodoItemResponse>> getFilteredTodoItem(@Valid @RequestBody TodoItemListRequest todoItemListRequest) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.getFilteredTodoItem(todoItemListRequest));
    }

    @GetMapping("item/sort-item/{listId}/{fieldName}")
    public ResponseEntity<List<TodoItemResponse>> getSortedTodoItem(@PathVariable Long listId,
                                                                    @PathVariable String fieldName,
                                                                    @RequestParam(value = "user", required = true) String user) {
        // validated the object here.
        return ResponseEntity.ok(todoItemService.getSortedTodoItem(listId, user, fieldName));
    }

}
