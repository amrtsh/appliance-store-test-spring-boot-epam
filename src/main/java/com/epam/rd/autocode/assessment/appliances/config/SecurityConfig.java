package com.epam.rd.autocode.assessment.appliances.config;

import com.epam.rd.autocode.assessment.appliances.config.handler.FormLoginSuccessHandler;
import com.epam.rd.autocode.assessment.appliances.config.handler.OAuth2SuccessHandler;
import com.epam.rd.autocode.assessment.appliances.config.jwt.JwtFilter;
import com.epam.rd.autocode.assessment.appliances.service.impl.CustomOAuth2UserService;
import com.epam.rd.autocode.assessment.appliances.service.impl.CustomUserDetailsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;
import org.springframework.web.filter.HiddenHttpMethodFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    private final CustomUserDetailsService customUserDetailsService;
    private final CustomOAuth2UserService customOAuth2UserService;
    private final OAuth2SuccessHandler oAuth2SuccessHandler;
    private final FormLoginSuccessHandler formLoginSuccessHandler;
    @Autowired
    private JwtFilter jwtFilter;

    public SecurityConfig(CustomUserDetailsService customUserDetailsService,
                          CustomOAuth2UserService customOAuth2UserService,
                          OAuth2SuccessHandler oAuth2SuccessHandler,
                          FormLoginSuccessHandler formLoginSuccessHandler) {
        this.customUserDetailsService = customUserDetailsService;
        this.customOAuth2UserService = customOAuth2UserService;
        this.oAuth2SuccessHandler = oAuth2SuccessHandler;
        this.formLoginSuccessHandler = formLoginSuccessHandler;
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(requests -> requests
                        .requestMatchers(HttpMethod.GET,
                                "/", "/login", "/customLogin", "/register", "/client/newClient", "/order/**", "/cart/**", "/logout", "/oauth2/**")
                        .permitAll()
                                .requestMatchers(HttpMethod.POST,
                                "client/register", "/login")
                        .permitAll()
//                        .requestMatchers(HttpMethod.POST,
//                                "/login", "/client/register", "/cart/**", "/order/**", "/appliance/appliances/add", "/oauth2/**")
//                        .hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.PATCH, "/order/{id}/status").hasRole("EMPLOYEE")
                        .requestMatchers(HttpMethod.DELETE, "/cart/delete-item", "/cart/{id}/delete").hasRole("CLIENT")
                        .requestMatchers(HttpMethod.DELETE, "/client/{id}/delete").hasRole("EMPLOYEE")
                        .requestMatchers("/client/**", "/employee/**", "/manufacture/**", "/appliance/**")
                        .hasRole("EMPLOYEE")

                        // Будь-які інші запити - автентифікація обов'язкова
                        .anyRequest().authenticated()
                )
                .formLogin(form -> form
                        .loginPage("/customLogin")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/", true)
                        .successHandler(formLoginSuccessHandler)
                        .permitAll())
                .oauth2Login(oauth -> oauth
                        .userInfoEndpoint(userInfo -> userInfo
                                .userService(customOAuth2UserService)
                        )
                        .successHandler(oAuth2SuccessHandler)
                )
                .logout(logout -> logout
                        .logoutRequestMatcher(new AntPathRequestMatcher("/logout", "GET"))
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/")
                        .invalidateHttpSession(true)
                        .clearAuthentication(true)
                        .deleteCookies("JSESSIONID", "JWT_TOKEN")// Видаляє куки (додай jwt, якщо використовуєш)
                        .permitAll()
                )
                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }


    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authManager(HttpSecurity http) throws Exception {
        AuthenticationManagerBuilder builder = http.getSharedObject(AuthenticationManagerBuilder.class);
        builder.userDetailsService(customUserDetailsService)
                .passwordEncoder(passwordEncoder());
        return builder.build();
    }

    @Bean
    public HiddenHttpMethodFilter hiddenHttpMethodFilter() {
        return new HiddenHttpMethodFilter();
    }

}
