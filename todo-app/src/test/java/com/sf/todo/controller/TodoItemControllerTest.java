package com.sf.todo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sf.todo.dto.*;
import com.sf.todo.service.TodoItemService;
import com.sf.todo.service.TodoListService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class TodoItemControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private TodoItemService todoItemService;

    @Mock
    private TodoListService todoListService;

    @InjectMocks
    private TodoItemController todoItemController;

    private TodoItemCreateRequest todoItemCreateRequest;
    private TodoItemResponse todoItemResponse;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(todoItemController).build();

        todoItemCreateRequest = new TodoItemCreateRequest();
        todoItemCreateRequest.setListId(1L);
        todoItemCreateRequest.setUserName("testuser");
        todoItemCreateRequest.setContent("Test Todo Item");
        todoItemCreateRequest.setPriority(1);

        todoItemResponse = TodoItemResponse.builder()
                .itemId(1L)
                .content("Test Todo Item")
                .status("PENDING")
                .priority(1)
                .createdBy("testuser")
                .createdAt(LocalDateTime.now())
                .updatedBy("testuser")
                .updatedAt(LocalDateTime.now())
                .build();
    }

    @Test
    void createTodoItem_ShouldReturnCreatedItem() throws Exception {
        when(todoItemService.createTodoItem(any(TodoItemCreateRequest.class)))
                .thenReturn(todoItemResponse);

        mockMvc.perform(post("/todo/api/item/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(todoItemCreateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.itemId").value(1L))
                .andExpect(jsonPath("$.content").value("Test Todo Item"))
                .andExpect(jsonPath("$.status").value("PENDING"))
                .andExpect(jsonPath("$.createdBy").value("testuser"));
    }

    @Test
    void createTodoItem_WithMissingFields_ShouldReturnBadRequest() throws Exception {
        TodoItemCreateRequest invalidRequest = new TodoItemCreateRequest();
        invalidRequest.setUserName("testuser");

        mockMvc.perform(post("/todo/api/item/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void getAllTodoItem_ShouldReturnTodoLists() throws Exception {
        List<TodoItemResponse> todoLists = new ArrayList<>();
        todoLists.add(todoItemResponse);
        TodoItemListRequest todoItemListRequest = new TodoItemListRequest();
        todoItemListRequest.setListId(1L);
        todoItemListRequest.setUserName("testuser");

        when(todoItemService.getAllTodoItemList(any(TodoItemListRequest.class))).thenReturn(todoLists);

        mockMvc.perform(post("/todo/api/item/get-todo-item")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(todoItemListRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].itemId").value(1L))
                .andExpect(jsonPath("$[0].content").value("Test Todo Item"))
                .andExpect(jsonPath("$[0].createdBy").value("testuser"));
    }

    @Test
    void deleteTodoItem_Success() throws Exception{
        TodoResponse response = new TodoResponse("Todo item deleted successfully");
        when(todoItemService.deleteTodoItem(anyLong(), anyLong(), anyString())).thenReturn(response);

        mockMvc.perform(delete("/todo/api/delete/1/item/1")
                .param("user", "testuser"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Todo item deleted successfully"));
    }


}