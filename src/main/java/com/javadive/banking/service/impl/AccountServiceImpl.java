package com.javadive.banking.service.impl;

import com.javadive.banking.dto.AccountDto;
import com.javadive.banking.entity.Account;
import com.javadive.banking.exception.AccountException;
import com.javadive.banking.mapper.AccountMapper;
import com.javadive.banking.repository.AccountRepository;
import com.javadive.banking.service.AccountService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    @Override
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public AccountDto getAccountById(Long id) {
        Account account = accountRepository.findById(id).orElseThrow(() ->
                new AccountException("Account does not exist"));
        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts = accountRepository.findAll();

        return accounts.stream().map(AccountMapper::mapToAccountDto).toList();
    }

    @Transactional
    @Override
    public AccountDto deposit(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() ->
                new AccountException("Account does not exist"));

        double total = account.getAccountBalance() + amount;
        account.setAccountBalance(total);
        Account savedAccount = accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Transactional
    @Override
    public AccountDto withdraw(Long id, double amount) {
        Account account = accountRepository.findById(id).orElseThrow(() ->
                new AccountException("Account does not exist"));

        if(account.getAccountBalance() < amount) {
            throw new AccountException("Insufficient amount");
        }

        double total = account.getAccountBalance() - amount;
        account.setAccountBalance(total);
        Account savedAccount = accountRepository.save(account);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    public void deleteAccount(Long id) {
             accountRepository.findById(id).orElseThrow(() ->
                new AccountException("Account does not exist"));

             accountRepository.deleteById(id);
    }
}