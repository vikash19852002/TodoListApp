package com.sf.todo.repository;

import com.sf.todo.entity.TodoList;
import com.sf.todo.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TodoListRepository extends JpaRepository<TodoList, Long> {

    @Query("SELECT todo from TodoList todo WHERE todo.ownerId = :user OR EXISTS " +
            "(SELECT 1 FROM UserListPermission ulp WHERE todo = ulp.todoList and ulp.users = :user)")
    List<TodoList> findAllByUsers(@Param("user") Users users);

    @Query("SELECT todo from TodoList todo WHERE todo.listId = :listId AND (todo.ownerId = :user OR EXISTS " +
            "(SELECT 1 FROM UserListPermission ulp WHERE todo = ulp.todoList and ulp.users = :user))")
    TodoList findAllByUsersAndList(@Param("user") Users users, @Param("listId") Long listId);

}
