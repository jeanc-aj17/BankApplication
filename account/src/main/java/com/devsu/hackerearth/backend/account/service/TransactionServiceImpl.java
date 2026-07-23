package com.devsu.hackerearth.backend.account.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.*;

import com.devsu.hackerearth.backend.account.model.*;
import com.devsu.hackerearth.backend.account.model.dto.*;
import com.devsu.hackerearth.backend.account.repository.*;

@Service
@Transactional
public class TransactionServiceImpl implements TransactionService {

    private final TransactionRepository transactionRepository;
    private final AccountRepository accountRepository;

    public TransactionServiceImpl(TransactionRepository transactionRepository, AccountRepository accountRepository) {
        this.transactionRepository = transactionRepository;
        this.accountRepository = accountRepository;
    }

    @Override
    public List<TransactionDto> getAll() {
        // Get all transactions
        // return null;
        return transactionRepository.findAll().stream().map(this::mapToDto)
                .collect(java.util.stream.Collectors.toList());
    }

    @Override
    public TransactionDto getById(Long id) {
        // Get transactions by id
        // return null;
        return transactionRepository.findById(id).map(this::mapToDto)
                .orElseThrow(() -> new IllegalArgumentException("Transacción no encontrada"));
    }

    @Override
    public TransactionDto create(TransactionDto tDto) {
        // Create transaction
        // return null;
        Account account = accountRepository.findById(tDto.getAccountId())
                .orElseThrow(() -> new IllegalArgumentException("Cuenta no encontrada"));

        double nuevoSaldo = account.getInitialAmount() + tDto.getAmount();

        if (nuevoSaldo < 0) {
            throw new IllegalArgumentException("Saldo no disponible");
        }

        account.setInitialAmount(nuevoSaldo);
        accountRepository.save(account);

        Transaction transaction = new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setDate(new java.util.Date());
        transaction.setType(tDto.getType());
        transaction.setAmount(tDto.getAmount());
        transaction.setBalance(nuevoSaldo);

        return mapToDto(transactionRepository.save(transaction));
    }

    @Override
    public List<BankStatementDto> getAllByAccountClientIdAndDateBetween(Long clientId, Date dateTransactionStart,
            Date dateTransactionEnd) {
        // Report
        // return null;
        return transactionRepository
                .findByAccountIdAndDateBetween(clientId, dateTransactionStart, dateTransactionEnd).stream()
                .map(this::mapToDtoBankStatementDto).collect(Collectors.toList());
    }

    @Override
    public TransactionDto getLastByAccountId(Long accountId) {
        // If you need it
        // return null;
        return transactionRepository.findTopByAccountIdOrderByDateDesc(accountId).map(this::mapToDto).orElse(null);
    }

    private TransactionDto mapToDto(Transaction t) {
        return new TransactionDto(t.getId(), t.getDate(), t.getType(), t.getAmount(), t.getBalance(), t.getAccountId());
    }

    private BankStatementDto mapToDtoBankStatementDto(Transaction t) {
        return new BankStatementDto(t.getDate(), null, null, null, 0.0, false, t.getType(), t.getAmount(),
                t.getBalance());
    }

}
