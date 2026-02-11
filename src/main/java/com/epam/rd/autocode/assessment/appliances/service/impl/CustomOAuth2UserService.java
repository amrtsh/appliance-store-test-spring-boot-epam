package com.epam.rd.autocode.assessment.appliances.service.impl;

import com.epam.rd.autocode.assessment.appliances.model.Client;
import com.epam.rd.autocode.assessment.appliances.model.Role;
import com.epam.rd.autocode.assessment.appliances.repository.ClientRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.user.DefaultOAuth2User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Optional;

@Service
public class CustomOAuth2UserService extends DefaultOAuth2UserService {

    private final ClientRepository clientRepository;

    public CustomOAuth2UserService(ClientRepository clientRepository) {
        this.clientRepository = clientRepository;
    }

    @Override
    public OAuth2User loadUser(OAuth2UserRequest userRequest) throws OAuth2AuthenticationException {

        OAuth2User oAuth2User = super.loadUser(userRequest);

        String email = oAuth2User.getAttribute("email");
        System.out.println("✅ CustomOAuth2UserService called: " + email);
        Optional<Client> clientOptional = clientRepository.findClientByEmail(email);

        Client newClient;
        if (clientOptional.isEmpty()) {
            newClient = new Client();
            newClient.setName(oAuth2User.getAttribute("name"));
            newClient.setEmail(email);
            newClient.setPassword("");
            newClient.setRole(Role.CLIENT);
            clientRepository.save(newClient);
        } else {
            newClient = clientOptional.get();
        }
        String roleName = "ROLE_" + newClient.getRole().name();
        GrantedAuthority authority = new SimpleGrantedAuthority(roleName);


        return new DefaultOAuth2User(
                Collections.singletonList(authority),
                oAuth2User.getAttributes(),
                "email"
        );
    }
}
