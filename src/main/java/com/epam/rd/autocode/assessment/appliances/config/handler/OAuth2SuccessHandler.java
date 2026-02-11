package com.epam.rd.autocode.assessment.appliances.config.handler;

import com.epam.rd.autocode.assessment.appliances.config.jwt.JwtCookieUtil;
import com.epam.rd.autocode.assessment.appliances.config.jwt.JwtUtil;
import com.epam.rd.autocode.assessment.appliances.service.impl.CustomUserDetailsService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class OAuth2SuccessHandler extends SimpleUrlAuthenticationSuccessHandler {
    private final JwtUtil jwtUtil;
    private final CustomUserDetailsService customUserDetailsService;
    private final JwtCookieUtil jwtCookieUtil;

    @Autowired
    public OAuth2SuccessHandler(JwtUtil jwtUtil,
                                CustomUserDetailsService customUserDetailsService,
                                JwtCookieUtil jwtCookieUtil) {
        this.jwtUtil = jwtUtil;
        this.customUserDetailsService = customUserDetailsService;
        this.jwtCookieUtil = jwtCookieUtil;
    }

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException {
        OAuth2User oAuth2User = (OAuth2User) authentication.getPrincipal();
        String email = oAuth2User.getAttribute("email");
        System.out.println("OAuth2SuccessHandler " + email);

        UserDetails userDetails = customUserDetailsService.loadUserByUsername(email);
        String token = jwtUtil.generateToken(userDetails);

        jwtCookieUtil.addJwtToCookie(response, token);

        response.sendRedirect("/");
    }
}
