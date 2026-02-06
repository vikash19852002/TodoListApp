package com.sf.todo.service;

import com.sf.todo.entity.Users;
import com.sf.todo.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final Logger logger = LoggerFactory.getLogger(UserService.class);

    @Transactional(readOnly = true)
    public Users getUserByUsername(String userName) {
        logger.info("Get user by user name: {}", userName);
        return userRepository.findUserByUserName(userName)
                .orElseThrow(() -> new IllegalArgumentException("User not found: " + userName));
    }
}
