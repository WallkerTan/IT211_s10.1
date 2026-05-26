package org.example.bt2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bt2.dto.CreateUserRequest;
import org.example.bt2.entity.User;
import org.example.bt2.repository.UserRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User createUser(CreateUserRequest request) {
        try {
            log.info("Bắt đầu tạo user: username={}, email={}",
                    request.getUsername(), request.getEmail());

            User user = User.builder()
                    .username(request.getUsername())
                    .email(request.getEmail())
                    .build();

            User savedUser = userRepository.save(user);

            log.info("Tạo user thành công: userId={}", savedUser.getId());

            return savedUser;

        } catch (DataAccessException e) {
            log.error("Lỗi database khi tạo user: username={}", request.getUsername(), e);
            throw e;
        }
    }
}
