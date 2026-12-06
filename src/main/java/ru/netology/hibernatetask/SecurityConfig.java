package ru.netology.hibernatetask;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true, jsr250Enabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/persons/by-city").permitAll()
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .defaultSuccessUrl("/persons/by-city?city=MOSCOW", false));
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return PasswordEncoderFactories.createDelegatingPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {
        var readOnly = User.withUsername("readUser")
                .password(passwordEncoder.encode("readPass"))
                .roles("READ")
                .build();

        var writeOnly = User.withUsername("writeUser")
                .password(passwordEncoder.encode("writePass"))
                .roles("WRITE")
                .build();

        var writeAndDelete = User.withUsername("powerUser")
                .password(passwordEncoder.encode("powerPass"))
                .roles("WRITE", "DELETE")
                .build();

        var fullAccess = User.withUsername("admin")
                .password(passwordEncoder.encode("admin123"))
                .roles("READ", "WRITE", "DELETE")
                .build();

        return new InMemoryUserDetailsManager(readOnly, writeOnly, writeAndDelete, fullAccess);
    }
}
