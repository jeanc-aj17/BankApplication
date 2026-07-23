package com.devsu.hackerearth.backend.account.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.account.model.Account;
import com.devsu.hackerearth.backend.account.model.dto.*;
import com.devsu.hackerearth.backend.account.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService {

    private final AccountRepository accountRepository;

    public AccountServiceImpl(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    @Override
    public List<AccountDto> getAll() {
        // Get all accounts
        // return null;
        return accountRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    public AccountDto getById(Long id) {
        // Get accounts by id
        // return null;
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada con id: " + id));
        return mapToDto(account);
    }

    @Override
    public AccountDto create(AccountDto accountDto) {
        // Create account
        // return null;
        Account account = mapToEntity(accountDto);
        Account savedAccount = accountRepository.save(account);
        return mapToDto(savedAccount);
    }

    @Override
    public AccountDto update(AccountDto accountDto) {
        if (accountDto == null || accountDto.getId() == null) {
            throw new IllegalArgumentException(
                    "El id de la cuenta es obligatorio para actualizar");
        }

        Account account = accountRepository.findById(accountDto.getId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Cuenta no encontrada con id: " + accountDto.getId()));

        account.setNumber(accountDto.getNumber());
        account.setType(accountDto.getType());
        account.setInitialAmount(accountDto.getInitialAmount());
        account.setActive(accountDto.getIsActive());
        account.setClientId(accountDto.getClientId());

        return mapToDto(accountRepository.save(account));
    }

    @Override
    public AccountDto partialUpdate(Long id, PartialAccountDto partialAccountDto) {
        // Partial update account
        // return null;
        Account account = accountRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada con id: " + id));

        if (partialAccountDto.getNumber() != null) {
            account.setNumber(partialAccountDto.getNumber());
        }
        if (partialAccountDto.getType() != null) {
            account.setType(partialAccountDto.getType());
        }
        if (partialAccountDto.getInitialAmount() != null) {
            account.setInitialAmount(partialAccountDto.getInitialAmount());
        }
        if (partialAccountDto.getIsActive() != null) {
            account.setActive(partialAccountDto.getIsActive());
        }
        if (partialAccountDto.getClientId() != null) {
            account.setClientId(partialAccountDto.getClientId());
        }

        Account updateAccount = accountRepository.save(account);
        return mapToDto(updateAccount);
    }

    @Override
    public void deleteById(Long id) {
        // Delete account
        if (!accountRepository.existsById(id)) {
            throw new IllegalArgumentException("Cuenta no encontrada con id: " + id);
        }
        accountRepository.deleteById(id);
    }

    private AccountDto mapToDto(Account account) {
        return new AccountDto(
                account.getId(),
                account.getNumber(),
                account.getType(),
                account.getInitialAmount(),
                account.isActive(),
                account.getClientId());
    }

    private Account mapToEntity(AccountDto dto) {
        Account account = new Account();
        account.setId(dto.getId());
        account.setNumber(dto.getNumber());
        account.setType(dto.getType());
        account.setInitialAmount(dto.getInitialAmount());
        account.setActive(dto.getIsActive());
        account.setClientId(dto.getClientId());
        return account;
    }

}
