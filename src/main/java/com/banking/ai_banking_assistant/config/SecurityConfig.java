package com.banking.ai_banking_assistant.config;

import com.banking.ai_banking_assistant.security.CustomerUserDetailsService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws  Exception {

        http.csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                                                    .requestMatchers("/h2-console/**")
                                                    .permitAll()
                                                    .anyRequest()
                                                    .authenticated()
                                            )
                    .authenticationProvider(authenticationProvider())
                    .httpBasic(Customizer.withDefaults()) ;

        http.headers(headers -> headers
                                        .frameOptions(frame -> frame
                                                                .sameOrigin()
                                                        )
                    ) ;
        return http.build() ;
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {

        DaoAuthenticationProvider provider =
                new DaoAuthenticationProvider(customerUserDetailsService);

        provider.setPasswordEncoder(passwordEncoder());

        return provider;
    }

    private final CustomerUserDetailsService customerUserDetailsService;

    public SecurityConfig(
            CustomerUserDetailsService customerUserDetailsService) {
        this.customerUserDetailsService = customerUserDetailsService;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception {
        return configuration.getAuthenticationManager();
    }
}
