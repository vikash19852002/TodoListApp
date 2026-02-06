INSERT INTO USERS(user_id, user_name, email, password, create_at)
VALUES (10001, 'VIKAS', 'vikas@gmail.com', 'pA$$w0rD', CURRENT_TIMESTAMP);

INSERT INTO USERS(user_id, user_name, email, password, create_at)
VALUES (10002, 'SLFL', 'slikflow@gmail.com', 'pA$$w0rD', CURRENT_TIMESTAMP);

INSERT INTO TODO_LIST(list_id, list_name, owner_id, created_at, updated_at)
VALUES (101, 'MyList', 10001, CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

INSERT INTO TODO_ITEMS (todo_item_id,todo_list_id, content, created_by, updated_by, priority,dueDate, status, created_at, updated_at)
VALUES(1001, 101, 'Code review and sign off', 10001, 10001, 1, CURRENT_TIMESTAMP,'PENDING', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);