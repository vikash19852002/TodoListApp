package com.sf.todo.entity;

import com.sf.todo.enums.PermissionType;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="user_list_permission")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class UserListPermission {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long listPermissionId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "listId", nullable = false)
    private TodoList todoList;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "userId", nullable = false)
    private Users users;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private PermissionType permissionType;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;


}
