package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.dto.request.auth.ClientAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ClientResponseDto;
import com.epam.rd.autocode.assessment.appliances.mapper.ClientMapper;
import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.model.Role;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import com.epam.rd.autocode.assessment.appliances.service.ClientService;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.context.annotation.ApplicationScope;

import java.util.List;
import java.util.Optional;

import static com.epam.rd.autocode.assessment.appliances.mapper.ClientMapper.domainToDto;

@Service
@ApplicationScope
@Slf4j
public class ClientServiceImpl implements ClientService {
    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    @Override
    public List<ClientResponseDto> getAllClients(@RequestParam(defaultValue = "0") int page,
                                                 @RequestParam(defaultValue = "3") int size,
                                                 @RequestParam(defaultValue = "id") String sortBy) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        List<ClientResponseDto> clientResponseDtos = clientRepository.findAll(pageable)
                .stream()
                .map(ClientMapper::domainToDto)
                .toList();
        return clientResponseDtos;
    }

    @Override
    public Optional<ClientResponseDto> getClientById(Long id) {
        return clientRepository.findById(id)
                .map(ClientMapper::domainToDto);
    }

    @Override
    public Optional<ClientResponseDto> findClientByEmail(String email) {
        return clientRepository.findClientByEmail(email)
                .map(ClientMapper::domainToDto);
    }

    @Override
    public void registerClient(ClientAuthDto clientAuthDto) {
        Client client = new Client();
        client.setName(clientAuthDto.getName());
        client.setEmail(clientAuthDto.getEmail());
        client.setPassword(passwordEncoder.encode(clientAuthDto.getPassword()));
        client.setRole(Role.CLIENT);
        client.setCard(clientAuthDto.getCard());
        clientRepository.save(client);
    }

    @Override
    public ClientResponseDto updateClient(Long id, ClientAuthDto clientAuthDto) {
        Client client = clientRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Client not found"));
        client.setName(clientAuthDto.getName());
        client.setEmail(clientAuthDto.getEmail());
        client.setPassword(clientAuthDto.getPassword());
        client.setCard(clientAuthDto.getCard());
        client = clientRepository.save(client);
        return domainToDto(client);
    }

    @Override
    public void deleteClient(Long id) {
        clientRepository.deleteById(id);
    }
}
