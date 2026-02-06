package com.sf.todo.repository;

import com.sf.todo.entity.TodoItems;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TodoItemsRepository extends JpaRepository<TodoItems, Long> {
}
