package com.sf.todo.repository;

import com.sf.todo.entity.TodoList;
import com.sf.todo.entity.Users;
import com.sf.todo.entity.UserListPermission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserListPermissionRepository extends JpaRepository<UserListPermission, Long> {

    public Optional<UserListPermission> findByTodoListAndUsers(TodoList todoList, Users users);

}
