package com.sf.todo.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sf.todo.dto.TodoItemCreateRequest;
import com.sf.todo.dto.TodoItemResponse;
import com.sf.todo.dto.TodoListCreateRequest;
import com.sf.todo.dto.TodoListResponse;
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

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@ExtendWith(MockitoExtension.class)
class TodoListControllerTest {

    private MockMvc mockMvc;

    private ObjectMapper objectMapper = new ObjectMapper();

    @Mock
    private TodoListService todoListService;

    @InjectMocks
    private TodoListController todoListController;

    private TodoItemCreateRequest todoItemCreateRequest;
    private TodoItemResponse todoItemResponse;
    private TodoListCreateRequest todoListCreateRequest;
    private TodoListResponse todoListResponse;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(todoListController).build();

        todoItemCreateRequest = new TodoItemCreateRequest();
        todoItemCreateRequest.setListId(1L);
        todoItemCreateRequest.setUserName("testuser");
        todoItemCreateRequest.setContent("Test Todo Item");
        todoItemCreateRequest.setPriority(1);

        todoListCreateRequest = new TodoListCreateRequest();
        todoListCreateRequest.setListName("Test list");
        todoListCreateRequest.setUserName("testuser");

        todoListResponse = TodoListResponse.builder()
                .listId(1L)
                .listName("Test list")
                .userName("testuser")
                .userId(1L)
                .permission("OWNER").build();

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
    void createTodoList_WithMissingFields_ShouldReturnBadRequest() throws Exception {
        TodoListCreateRequest invalidRequest = new TodoListCreateRequest();
        invalidRequest.setUserName("testuser");

        mockMvc.perform(post("/todo/api/list/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidRequest)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void createTodoList_ShouldBeSuccess() throws Exception {
        when(todoListService.createTodoList(any(TodoListCreateRequest.class)))
                .thenReturn(todoListResponse);
        mockMvc.perform(post("/todo/api/list/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(todoListCreateRequest)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.listName").value("Test list"))
                .andExpect(jsonPath("$.userName").value("testuser"));
    }

    @Test
    void getAllTodoItem_ShouldReturnTodoLists() throws Exception {
        List<TodoListResponse> todoLists = new ArrayList<>();
        TodoListResponse todoListResponse = TodoListResponse.builder()
                .listId(1L)
                .listName("Test List")
                .userName("testuser")
                .userId(1L)
                .permission("OWNER")
                .todoItems(List.of(todoItemResponse))
                .createdAt(LocalDateTime.now())
                .build();
        todoLists.add(todoListResponse);

        when(todoListService.getAllTodoList(anyString())).thenReturn(todoLists);

        mockMvc.perform(get("/todo/api/list/get-all").param("user", "testuser"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].listId").value(1L))
                .andExpect(jsonPath("$[0].listName").value("Test List"))
                .andExpect(jsonPath("$[0].userName").value("testuser"));
    }

}