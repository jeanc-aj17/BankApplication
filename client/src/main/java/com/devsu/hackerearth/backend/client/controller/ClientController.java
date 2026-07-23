package com.devsu.hackerearth.backend.client.controller;

import java.util.List;

import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.devsu.hackerearth.backend.client.model.dto.*;
import com.devsu.hackerearth.backend.client.service.ClientService;

@RestController
@RequestMapping("/api/clients")
public class ClientController {

	private final ClientService clientService;

	public ClientController(ClientService clientService) {
		this.clientService = clientService;
	}

	@GetMapping
	public ResponseEntity<List<ClientDto>> getAll() {
		// api/clients
		// Get all clients
		// return null;
		List<ClientDto> clients = clientService.getAll();
		return ResponseEntity.ok(clients);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ClientDto> get(@PathVariable Long id) {
		ClientDto client = clientService.getById(id);

		if (client == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(client);
	}

	@PostMapping
	public ResponseEntity<ClientDto> create(@RequestBody ClientDto clientDto) {
		// api/clients
		// Create client
		// return null;
		ClientDto createdClient = clientService.create(clientDto);
		return ResponseEntity.status(HttpStatus.CREATED).body(createdClient);
	}

	@PutMapping("/{id}")
	public ResponseEntity<ClientDto> update(
			@PathVariable Long id,
			@RequestBody ClientDto clientDto) {

		ClientDto existingClient = clientService.getById(id);

		if (existingClient == null) {
			return ResponseEntity.notFound().build();
		}

		existingClient.setDni(clientDto.getDni());
		existingClient.setName(clientDto.getName());
		existingClient.setPassword(clientDto.getPassword());
		existingClient.setGender(clientDto.getGender());
		existingClient.setAge(clientDto.getAge());
		existingClient.setAddress(clientDto.getAddress());
		existingClient.setPhone(clientDto.getPhone());
		existingClient.setActive(clientDto.isActive());

		ClientDto updatedClient = clientService.update(existingClient);

		if (updatedClient == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(updatedClient);
	}

	@PatchMapping("/{id}")
	public ResponseEntity<ClientDto> partialUpdate(
			@PathVariable Long id,
			@RequestBody PartialClientDto partialClientDto) {

		ClientDto patchedClient = clientService.partialUpdate(id, partialClientDto);

		if (patchedClient == null) {
			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok(patchedClient);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		ClientDto client = clientService.getById(id);

		if (client == null) {
			return ResponseEntity.notFound().build();
		}

		clientService.deleteById(id);
		return ResponseEntity.noContent().build();
	}
}
