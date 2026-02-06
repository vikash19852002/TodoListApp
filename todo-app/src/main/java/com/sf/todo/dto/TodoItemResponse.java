package com.sf.todo.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.Date;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TodoItemResponse {

    private Long itemId;
    private String content;
    private String status;
    private Integer priority;
    private String createdBy;
    private Date dueDate;
    private LocalDateTime createdAt;
    private String updatedBy;
    private LocalDateTime updatedAt;

}
