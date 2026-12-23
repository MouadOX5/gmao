package ma.gmao.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    @Profile("dev")
    public SecurityFilterChain devSecurityFilterChain(
            HttpSecurity http
    ) throws Exception {

        String[] endpointsDev = {

                "/api/utilisateurs",
                "/api/utilisateurs/**",

                "/api/sites",
                "/api/sites/**",

                "/api/ateliers",
                "/api/ateliers/**",

                "/api/types-machines",
                "/api/types-machines/**",

                "/api/equipements",
                "/api/equipements/**"
        };

        http
                .csrf(csrf -> csrf
                        .ignoringRequestMatchers(endpointsDev)
                )
                .sessionManagement(session -> session
                        .sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(endpointsDev).permitAll()
                        .anyRequest().authenticated()
                );

        return http.build();
    }
}