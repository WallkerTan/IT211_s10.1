package org.example.bt2.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.bt2.dto.CreateAccountRequest;
import org.example.bt2.entity.User;
import org.example.bt2.entity.UserAccount;
import org.example.bt2.repository.UserAccountRepository;
import org.example.bt2.repository.UserRepository;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository userAccountRepository;

    public UserAccount createAccount(CreateAccountRequest request) {
        try {
            log.info("Bắt đầu tạo tài khoản thanh toán: userId={}, balance={}",
                    request.getUserId(), request.getBalance());

            User user = userRepository.findById(request.getUserId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy user khi tạo account: userId={}",
                                request.getUserId());
                        return new IllegalArgumentException("Không tìm thấy người dùng");
                    });

            UserAccount account = UserAccount.builder()
                    .user(user)
                    .balance(request.getBalance())
                    .build();

            UserAccount savedAccount = userAccountRepository.save(account);

            log.info("Tạo account thành công: accountId={}, userId={}, balance={}",
                    savedAccount.getId(), user.getId(), savedAccount.getBalance());

            return savedAccount;

        } catch (DataAccessException e) {
            log.error("Lỗi database khi tạo account: userId={}", request.getUserId(), e);
            throw e;
        }
    }
}
