package org.example.bt2.repository;

import org.example.bt2.entity.User;
import org.example.bt2.entity.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserAccountRepository extends JpaRepository<UserAccount, Long> {

    Optional<UserAccount> findByUser(User user);
}
