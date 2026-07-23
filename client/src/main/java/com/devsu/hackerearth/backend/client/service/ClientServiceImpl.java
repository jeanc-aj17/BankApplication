package com.devsu.hackerearth.backend.client.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.devsu.hackerearth.backend.client.model.Client;
import com.devsu.hackerearth.backend.client.model.dto.*;
import com.devsu.hackerearth.backend.client.repository.ClientRepository;

@Service
public class ClientServiceImpl implements ClientService {

	private final ClientRepository clientRepository;

	public ClientServiceImpl(ClientRepository clientRepository) {
		this.clientRepository = clientRepository;
	}

	@Override
	public List<ClientDto> getAll() {
		// Get all clients
		// return null;
		return clientRepository.findAll().stream()
				.map(this::mapToDto)
				.collect(Collectors.toList());
	}

	@Override
	public ClientDto getById(Long id) {
		// Get clients by id
		// return null;
		Client client = clientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Client not found"));
		return mapToDto(client);
	}

	@Override
	public ClientDto create(ClientDto clientDto) {
		// Create client
		// return null;
		Client client = new Client();
		client.setDni(clientDto.getDni());
		client.setName(clientDto.getName());
		client.setPassword(clientDto.getPassword());
		client.setGender(clientDto.getGender());
		client.setAge(clientDto.getAge());
		client.setAddress(clientDto.getAddress());
		client.setPhone(clientDto.getPhone());
		client.setActive(clientDto.isActive());

		Client savedClient = clientRepository.save(client);
		return mapToDto(savedClient);
	}

	@Override
	public ClientDto update(ClientDto clientDto) {
		if (clientDto == null || clientDto.getId() == null) {
			throw new IllegalArgumentException(
					"El id del cliente es obligatorio para actualizar");
		}

		Client existingClient = clientRepository.findById(clientDto.getId())
				.orElseThrow(() -> new RuntimeException("Client not found"));

		updatedEntity(existingClient, clientDto);

		return mapToDto(clientRepository.save(existingClient));
	}

	@Override
	public ClientDto partialUpdate(
			Long id,
			PartialClientDto partialClientDto) {

		Client existingClient = clientRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Client not found"));

		if (partialClientDto.getName() != null) {
			existingClient.setName(partialClientDto.getName());
		}

		if (partialClientDto.getGender() != null) {
			existingClient.setGender(partialClientDto.getGender());
		}

		if (partialClientDto.getAddress() != null) {
			existingClient.setAddress(partialClientDto.getAddress());
		}

		if (partialClientDto.getPhone() != null) {
			existingClient.setPhone(partialClientDto.getPhone());
		}

		if (partialClientDto.getStatus() != null) {
			existingClient.setActive(partialClientDto.getStatus());
		}

		Client updatedClient = clientRepository.save(existingClient);
		return mapToDto(updatedClient);
	}

	@Override
	public void deleteById(Long id) {
		// Delete client
		if (!clientRepository.existsById(id)) {
			throw new RuntimeException("Client not found");
		}
		clientRepository.deleteById(id);
	}

	private ClientDto mapToDto(Client client) {
		ClientDto dto = new ClientDto(
				client.getId(),
				client.getDni(),
				client.getName(),
				client.getPassword(),
				client.getGender(),
				client.getAge(),
				client.getAddress(),
				client.getPhone(),
				client.isActive());
		return dto;
	}

	private void updatedEntity(Client client, ClientDto dto) {
		client.setDni(dto.getDni());
		client.setName(dto.getName());
		client.setPassword(dto.getPassword());
		client.setGender(dto.getGender());
		client.setAge(dto.getAge());
		client.setAddress(dto.getAddress());
		client.setPhone(dto.getPhone());
		client.setActive(dto.isActive());
	}

}
