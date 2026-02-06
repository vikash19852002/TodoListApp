package com.sf.todo.entity;

import com.sf.todo.enums.Status;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.Date;

@Entity
@Table(name="todo_items")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class TodoItems {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long todoItemId;

    @Column(nullable = false)
    private String content;

    @Column
    private Integer priority;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Status status;

    @Column
    private Date duedate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "todoList_id", nullable = false)
    private TodoList todoList;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "created_by", nullable = false)
    private Users createdBy;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "updated_by", nullable = false)
    private Users updatedBy;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private LocalDateTime updatedAt;


}
