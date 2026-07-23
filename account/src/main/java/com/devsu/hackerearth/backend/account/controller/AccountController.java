
package com.devsu.hackerearth.backend.account.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.devsu.hackerearth.backend.account.model.dto.*;
import com.devsu.hackerearth.backend.account.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {
		this.accountService = accountService;
	}

	@GetMapping
	public ResponseEntity<List<AccountDto>> getAll() {
		// api/accounts
		// Get all accounts
		// return null;
		return ResponseEntity.ok(accountService.getAll());
	}

	@GetMapping("/{id}")
	public ResponseEntity<AccountDto> get(@PathVariable Long id) {
		try {
			AccountDto account = accountService.getById(id);

			if (account == null) {
				return ResponseEntity.notFound().build();
			}

			return ResponseEntity.ok(account);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@PostMapping
	public ResponseEntity<AccountDto> create(@RequestBody AccountDto accountDto) {
		// api/accounts
		// Create accounts
		// return null;
		return ResponseEntity.status(HttpStatus.CREATED).body(accountService.create(accountDto));
	}

	@PutMapping("/{id}")
	public ResponseEntity<AccountDto> update(
			@PathVariable Long id,
			@RequestBody AccountDto accountDto) {

		AccountDto existingAccount = accountService.getById(id);

		if (existingAccount == null) {
			return ResponseEntity.notFound().build();
		}

		existingAccount.setNumber(accountDto.getNumber());
		existingAccount.setType(accountDto.getType());
		existingAccount.setInitialAmount(accountDto.getInitialAmount());
		existingAccount.setIsActive(accountDto.getIsActive());
		existingAccount.setClientId(accountDto.getClientId());

		AccountDto updatedAccount = accountService.update(existingAccount);

		if (updatedAccount == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(updatedAccount);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<AccountDto> partialUpdate(
			@PathVariable Long id,
			@RequestBody PartialAccountDto partialAccountDto) {

		try {
			AccountDto updatedAccount = accountService.partialUpdate(id, partialAccountDto);

			if (updatedAccount == null) {
				return ResponseEntity.notFound().build();
			}

			return ResponseEntity.ok(updatedAccount);
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		try {
			AccountDto account = accountService.getById(id);

			if (account == null) {
				return ResponseEntity.notFound().build();
			}

			accountService.deleteById(id);
			return ResponseEntity.noContent().build();
		} catch (RuntimeException e) {
			return ResponseEntity.notFound().build();
		}
	}
}
