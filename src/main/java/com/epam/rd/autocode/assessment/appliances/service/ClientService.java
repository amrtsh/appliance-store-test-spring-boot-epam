package com.epam.rd.autocode.assessment.appliances.service;

import com.epam.rd.autocode.assessment.appliances.dto.request.auth.ClientAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ClientResponseDto;

import java.util.List;
import java.util.Optional;

public interface ClientService {
    List<ClientResponseDto> getAllClients(int page, int size, String sortBy);

    Optional<ClientResponseDto> getClientById(Long id);

    Optional<ClientResponseDto> findClientByEmail(String email);

    void registerClient(ClientAuthDto clientAuthDto);

    ClientResponseDto updateClient(Long id, ClientAuthDto clientAuthDto);

    void deleteClient(Long id);
}
