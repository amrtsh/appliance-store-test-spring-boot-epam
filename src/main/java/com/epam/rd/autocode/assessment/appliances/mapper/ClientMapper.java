package com.epam.rd.autocode.assessment.appliances.mapper;

import com.epam.rd.autocode.assessment.appliances.dto.request.ClientRequestDto;
import com.epam.rd.autocode.assessment.appliances.dto.request.auth.ClientAuthDto;
import com.epam.rd.autocode.assessment.appliances.dto.response.ClientResponseDto;
import com.epam.rd.autocode.assessment.appliances.model.Client;

public class ClientMapper {
    public static Client authToDomain(ClientAuthDto clientAuthDto) {
        Client client = new Client();
        client.setName(clientAuthDto.getName());
        client.setEmail(clientAuthDto.getEmail());
        client.setPassword(clientAuthDto.getPassword());
        client.setCard(clientAuthDto.getCard());
        return client;
    }

    public static Client requestToDomain(ClientRequestDto clientRequestDto) {
        Client client = new Client();
        client.setId(clientRequestDto.getId());
        client.setName(clientRequestDto.getName());
        client.setEmail(clientRequestDto.getEmail());
        client.setCard(clientRequestDto.getCard());
        return client;
    }

    public static ClientResponseDto domainToDto(Client client) {
        return new ClientResponseDto(
                client.getId(),
                client.getName(),
                client.getEmail(),
                client.getCard(),
                client.getRole());
    }
}
