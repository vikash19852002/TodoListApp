package com.sf.todo.service;

import com.sf.todo.dto.*;
import com.sf.todo.entity.TodoList;
import com.sf.todo.entity.Users;
import com.sf.todo.entity.UserListPermission;
import com.sf.todo.enums.PermissionType;
import com.sf.todo.exception.BadRequestException;
import com.sf.todo.repository.TodoItemsRepository;
import com.sf.todo.repository.TodoListRepository;
import com.sf.todo.repository.UserListPermissionRepository;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class TodoListService {

    private final TodoListRepository todoListRepository;
    private final TodoItemsRepository todoItemsRepository;
    private final UserService userService;
    private final UserListPermissionRepository userListPermissionRepository;
    private final RedisMessageService redisMessageService;
    private TodoMapper todoMapper;
    private final Logger logger = LoggerFactory.getLogger(TodoListService.class);

    @Transactional
    public TodoListResponse createTodoList(TodoListCreateRequest todoListCreateRequest) {
        logger.info("CreateTodoList method called!");
        Users users = userService.getUserByUsername(todoListCreateRequest.getUserName());
        TodoList todoList = TodoList.builder()
                .listName(todoListCreateRequest.getListName())
                .ownerId(users)
                .items(new ArrayList<>())
                .createdAt(LocalDateTime.now())
                .permissions(new ArrayList<>()).build();
        todoList = todoListRepository.save(todoList);

        return convertTodoListObj(todoList, users);
    }

    @Transactional
    public TodoResponse shareTodoList(Long listId, String userName, TodoListShareRequest todoListShareRequest) {
        logger.info("shareTodoList method called!");
        Users users = userService.getUserByUsername(userName);
        TodoList todoList = todoListRepository.findById(listId)
                .orElseThrow(() -> new IllegalArgumentException("No list found by list id:" + listId));
        if (!todoList.getOwnerId().getUserName().equals(userName)) {
            throw new SecurityException("User doesn't have rights to assign permission");
        }
        PermissionType permission = PermissionType.valueOf(todoListShareRequest.getPermission());
        Users targetUser = userService.getUserByUsername(todoListShareRequest.getUserName());
        UserListPermission userListPermission = userListPermissionRepository.findByTodoListAndUsers(todoList, targetUser)
                .orElse(UserListPermission.builder().todoList(todoList).users(targetUser).build());

        userListPermission.setPermissionType(permission);
        userListPermissionRepository.save(userListPermission);

        return new TodoResponse("The list has been shared successfully!");
    }


    @Transactional(readOnly = true)
    public List<TodoListResponse> getAllTodoList(String userName) {
        logger.info("getAllTodoList method called!");
        Users users = userService.getUserByUsername(userName);
        List<TodoList> todoList = todoListRepository.findAllByUsers(users);
        return todoList.stream().map(obj -> convertTodoListObj(obj, users)).toList();
    }

    private TodoListResponse convertTodoListObj(TodoList todoList, Users currentUser) {
        String permission;
        if (todoList.getOwnerId().getUserId().equals(currentUser.getUserId())) {
            permission = "OWNER";
        } else {
            Optional<UserListPermission> userListPermission = userListPermissionRepository.findByTodoListAndUsers(todoList, currentUser);
            permission = userListPermission.map(obj -> obj.getPermissionType() == PermissionType.EDIT ? "EDIT" : "VIEW")
                    .orElse("VIEW");
        }

        List<TodoItemResponse> todoItemResponse = todoList.getItems().stream()
                .map(todoObj -> todoMapper.convertTodoItemObj(todoObj))
                .toList();

        return TodoListResponse.builder()
                .listId(todoList.getListId())
                .listName(todoList.getListName())
                .userId(todoList.getOwnerId().getUserId())
                .userName(todoList.getOwnerId().getUserName())
                .createdAt(todoList.getCreatedAt())
                .todoItems(todoItemResponse)
                .permission(permission).build();
    }

}
