package com.sf.todo.service;

import com.sf.todo.dto.*;
import com.sf.todo.dto.websocket.TodoEvent;
import com.sf.todo.entity.TodoItems;
import com.sf.todo.entity.TodoList;
import com.sf.todo.entity.UserListPermission;
import com.sf.todo.entity.Users;
import com.sf.todo.enums.PermissionType;
import com.sf.todo.enums.Status;
import com.sf.todo.exception.BadRequestException;
import com.sf.todo.repository.TodoItemsRepository;
import com.sf.todo.repository.TodoListRepository;
import com.sf.todo.repository.UserListPermissionRepository;
import io.micrometer.common.util.StringUtils;
import lombok.AllArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.function.BiFunction;

@Service
@AllArgsConstructor
public class TodoItemService {

    private final TodoListRepository todoListRepository;
    private final TodoItemsRepository todoItemsRepository;
    private final UserService userService;
    private final UserListPermissionRepository userListPermissionRepository;
    private final RedisMessageService redisMessageService;
    private final Logger logger = LoggerFactory.getLogger(TodoItemService.class);

    private TodoMapper todoMapper;


    @Transactional
    public TodoItemResponse createTodoItem(TodoItemCreateRequest todoItemReq) {
        logger.info("CreateTodoItem method called!");
        Users user = userService.getUserByUsername(todoItemReq.getUserName());

        TodoList todoList = validateAndGetTodo(todoItemReq.getListId(), user, PermissionType.EDIT);

        TodoItems todoItem = TodoItems.builder()
                .createdBy(user)
                .todoList(todoList)
                .content(todoItemReq.getContent())
                .status(todoItemReq.getStatus() != null ? Status.valueOf(todoItemReq.getStatus()) : Status.PENDING)
                .updatedBy(user)
                .duedate(todoItemReq.getDueDate())
                .priority(todoItemReq.getPriority())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        todoItem = todoItemsRepository.save(todoItem);
        logger.info("CreateTodoItem is saved in DB");

        return sendTodoEvent(todoItem, user, todoList, "TODO_ITEM_CREATED");
    }

    @Transactional
    public TodoResponse deleteTodoItem(Long listId, Long todoItemId, String userName) {
        logger.info("deleteTodoItem method called!");
        Users user = userService.getUserByUsername(userName);
        TodoList todoList = validateAndGetTodo(listId, user, PermissionType.EDIT);

        if (!todoItemsRepository.existsById(todoItemId)) {
            throw new BadRequestException("Todo Item not found for todoItem id: " + todoItemId);
        }
        todoItemsRepository.deleteById(todoItemId);
        logger.info("TodoItem is deleted from DB: {}", todoItemId);

        // Create a TODOEvent and publish the message to Redis for websocket
        TodoEvent todoEvent = TodoEvent.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .todoListId(todoList.getListId())
                .todoListName(todoList.getListName())
                .eventType("TODO_ITEM_DELETED")
                .todoItemId(todoItemId)
                .build();
        redisMessageService.publishTodoItem(todoEvent);
        return new TodoResponse("Item has been deleted successfully!");

    }

    @Transactional
    public TodoItemResponse updateTodoItem(Long listId, Long todoItemId, String userName, TodoItemUpdateRequest todoItemReq) {
        logger.info("updateTodoItem method called!");
        Users user = userService.getUserByUsername(userName);
        TodoList todoList = validateAndGetTodo(listId, user, PermissionType.EDIT);

        TodoItems todoItems = todoItemsRepository.findById(todoItemId)
                .orElseThrow(() -> new BadRequestException("Todo Item not found for todoItem id: " + todoItemId));

        if (todoItemReq.getContent() != null) {
            todoItems.setContent(todoItemReq.getContent());
        }
        if (todoItemReq.getStatus() != null) {
            todoItems.setStatus(Status.valueOf(todoItemReq.getStatus()));
        }
        if (todoItemReq.getPriority() != null) {
            todoItems.setPriority(todoItemReq.getPriority());
        }
        if (todoItemReq.getDueDate() != null) {
            todoItems.setDuedate(todoItemReq.getDueDate());
        }

        todoItemsRepository.save(todoItems);
        logger.info("TodoItem is updated!");
        return sendTodoEvent(todoItems, user, todoList, "TODO_ITEM_UPDATED");

    }

    @Transactional(readOnly = true)
    public List<TodoItemResponse> getAllTodoItemList(TodoItemListRequest todoItemListRequest) {
        logger.info("getAllTodoItemList method called!");
        Users users = userService.getUserByUsername(todoItemListRequest.getUserName());
        TodoList todoList = todoListRepository.findAllByUsersAndList(users, todoItemListRequest.getListId());
        if (todoList == null) {
            throw new SecurityException("The given list doesn't exist or user doesn't have access on the list.");
        }
        return todoList.getItems().stream().map(object -> todoMapper.convertTodoItemObj(object)).toList();
    }


    @Transactional(readOnly = true)
    public List<TodoItemResponse> getFilteredTodoItem(TodoItemListRequest todoItemListRequest) {
        logger.info("getFilteredTodoItem method called!");
        if (StringUtils.isEmpty(todoItemListRequest.getFilterStatus()) ||
                !Status.isValid(todoItemListRequest.getFilterStatus())) {
            throw new BadRequestException("Status is missing or invalid for Todo item.");
        }
        Users users = userService.getUserByUsername(todoItemListRequest.getUserName());
        TodoList todoList = todoListRepository.findAllByUsersAndList(users, todoItemListRequest.getListId());
        return todoList.getItems().stream()
                .filter(todoItem -> todoItemListRequest.getFilterStatus().equalsIgnoreCase(todoItem.getStatus().toString()))
                .map(object -> todoMapper.convertTodoItemObj(object)).toList();
    }


    @Transactional(readOnly = true)
    public List<TodoItemResponse> getSortedTodoItem(Long listId, String userName, String field) {
        logger.info("getSortedTodoItem method called!");
        Users users = userService.getUserByUsername(userName);
        TodoList todoList = todoListRepository.findAllByUsersAndList(users, listId);
        BiFunction<TodoItems, TodoItems, Integer> compare = (o1, o2) ->  o1.getPriority().compareTo(o2.getPriority());
        return todoList.getItems().stream().sorted(getSortingComparator().apply(field.toLowerCase(), true))
                .map(object -> todoMapper.convertTodoItemObj(object)).toList();
    }

    private TodoItemResponse sendTodoEvent(TodoItems todoItem, Users user, TodoList todoList, String event) {
        TodoItemResponse todoItemResponse = todoMapper.convertTodoItemObj(todoItem);

        // Create a TODOEvent and publish the message to Redis for websocket
        TodoEvent todoEvent = TodoEvent.builder()
                .userId(user.getUserId())
                .userName(user.getUserName())
                .todoListId(todoList.getListId())
                .todoListName(todoList.getListName())
                .eventType(event)
                .todoItemId(todoItemResponse.getItemId())
                .data(todoItemResponse.getContent())
                .priority(todoItemResponse.getPriority())
                .dueDate(todoItemResponse.getDueDate())
                .status(todoItemResponse.getStatus())
                .createdBy(todoItemResponse.getCreatedBy())
                .build();
        redisMessageService.publishTodoItem(todoEvent);
        return todoItemResponse;
    }

    private TodoList validateAndGetTodo(Long listId, Users user, PermissionType permissionType) {
        TodoList todoList = todoListRepository.findById(listId).orElseThrow(() -> new IllegalArgumentException("List id not found"));

        if (todoList.getOwnerId().getUserId().equals(user.getUserId())) {
            return todoList;
        }
        UserListPermission listPermission = userListPermissionRepository.findByTodoListAndUsers(todoList, user)
                .orElseThrow(() -> new IllegalArgumentException("No TodoList permission found for user: " + user.getUserName()));

        if (permissionType == PermissionType.EDIT && listPermission.getPermissionType() != permissionType) {
            throw new SecurityException("Edit permission is missing for user: " + user.getUserName());
        }
        return todoList;
    }

    private BiFunction<String, Boolean, Comparator<TodoItems>> getSortingComparator() {
        // BiFunction takes (fieldName, order) and returns a Comparator
       return
                (field, ascending) -> {
                    Comparator<TodoItems> comp = switch (field) {
                        case "priority" -> Comparator.comparing(TodoItems::getPriority);
                        case "duedate" -> Comparator.comparing(TodoItems::getDuedate);
                        case "content" -> Comparator.comparing(TodoItems::getContent);
                        default -> throw new IllegalArgumentException("Unknown sorting field: " + field);
                    };
                    return ascending ? comp : comp.reversed();
                };
    }




}
