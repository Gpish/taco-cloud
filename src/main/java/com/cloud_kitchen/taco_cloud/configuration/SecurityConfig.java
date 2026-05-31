package com.cloud_kitchen.taco_cloud.configuration;

import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationFilter;
import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationProvider;
import com.cloud_kitchen.taco_cloud.repositories.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.annotation.web.configurers.HeadersConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.springframework.boot.security.autoconfigure.web.servlet.PathRequest.toH2Console;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

//    @Autowired
//    private ObjectMapper objectMapper;

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            EmailPasswordAuthenticationProvider emailPasswordAuthenticationProvider
    ) throws Exception {

        EmailPasswordAuthenticationFilter emailPasswordAuthenticationFilter =
                new EmailPasswordAuthenticationFilter("/api/auth/login", new ObjectMapper());
        emailPasswordAuthenticationFilter.setAuthenticationManager(getAuthenticationManager(emailPasswordAuthenticationProvider));

        return http
                .csrf(AbstractHttpConfigurer::disable)      // disable csrf protection for post requests secured via csrf token
                .cors(AbstractHttpConfigurer::disable)
                .headers(headers -> headers
                        .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))    // for h2 console
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/", "/auth/**", "/images/**", "/css/**", "/js/**").permitAll()
                        .requestMatchers("/error").permitAll()
                        .requestMatchers(toH2Console()).permitAll()     // for h2 console
                        .anyRequest().hasRole("USER"))      // permit users with USER role
//                .httpBasic(Customizer.withDefaults())       // for login pop up
                .httpBasic(AbstractHttpConfigurer::disable)
                .formLogin(AbstractHttpConfigurer::disable)
                .authenticationProvider(emailPasswordAuthenticationProvider)
//                .formLogin(form -> form
//                        .loginPage("/auth/login")
//                        .loginProcessingUrl("/api/auth/login")
//                        .permitAll())
//                .userDetailsService(userService)    // only sets the local(not global(Authentication Manager)) mechanism for these endpoints only
                .addFilterAt(
                        emailPasswordAuthenticationFilter,
                        UsernamePasswordAuthenticationFilter.class
                )
                .build();
    }

    @Bean
    public PasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager getAuthenticationManager(EmailPasswordAuthenticationProvider emailPasswordAuthenticationProvider){
        return new ProviderManager(List.of(emailPasswordAuthenticationProvider));
    }

//    @Bean
//    public EmailPasswordAuthenticationFilter emailPasswordAuthenticationFilter(String defaultProcessFilterUrl) {
//        return new EmailPasswordAuthenticationFilter(defaultProcessFilterUrl);
//    }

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
}
