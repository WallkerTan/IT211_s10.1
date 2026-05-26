package org.example.bt2.controller;

import lombok.RequiredArgsConstructor;
import org.example.bt2.dto.CreateAccountRequest;
import org.example.bt2.entity.UserAccount;
import org.example.bt2.service.AccountService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    @PostMapping
    public UserAccount createAccount(@RequestBody CreateAccountRequest request) {
        return accountService.createAccount(request);
    }
}
