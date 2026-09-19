package com.cloud_kitchen.taco_cloud.configuration;

import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationFilter;
import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationProvider;
import com.cloud_kitchen.taco_cloud.repositories.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@Configuration
public class ApplicationConfig {

    @Bean
    public UserDetailsService userDetailsService(UserRepository userRepository) {
        return username -> userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }

    @Bean
    public UserDetailsService userDetailsServiceInMemory() {
        UserDetails user = User.builder()
                .username("user")
                .password("{noop}saas")     // {bcrypt} denoting the encoder
                .roles("USER")      // adds prefix "ROLE_" automatically
                .build();

        return new InMemoryUserDetailsManager(user);
    }

    @Bean
    public AuthenticationManager getAuthenticationManager(EmailPasswordAuthenticationProvider emailPasswordAuthenticationProvider){
        return new ProviderManager(List.of(emailPasswordAuthenticationProvider));
    }

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

//    @Bean   // to configure which UserDetailsService to use out of 3
//    public AuthenticationManager authenticationManagerBean(
//            @Qualifier("UserService") UserDetailsService userDetailsService,
//            PasswordEncoder passwordEncoder
//    ) {
//        DaoAuthenticationProvider daoAuthenticationProvider = new DaoAuthenticationProvider(userDetailsService);
//        daoAuthenticationProvider.setPasswordEncoder(passwordEncoder);
//
//        return new ProviderManager(List.of(daoAuthenticationProvider));
//    }

}
