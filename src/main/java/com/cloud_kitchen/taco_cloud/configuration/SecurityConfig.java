package com.cloud_kitchen.taco_cloud.configuration;

import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationFilter;
import com.cloud_kitchen.taco_cloud.customAuth.EmailPasswordAuthenticationProvider;
import com.cloud_kitchen.taco_cloud.customAuth.JwtTokenAuthenticationFilter;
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
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.OrRequestMatcher;
import org.springframework.security.web.util.matcher.RegexRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.util.AntPathMatcher;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

import static org.springframework.boot.security.autoconfigure.web.servlet.PathRequest.toH2Console;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

//    @Autowired
//    private ObjectMapper objectMapper;
    @Autowired private AuthenticationManager authenticationManager;
    @Autowired private JwtTokenAuthenticationFilter jwtTokenAuthenticationFilter;

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http,
            EmailPasswordAuthenticationProvider emailPasswordAuthenticationProvider
    ) throws Exception {

//        EmailPasswordAuthenticationFilter emailPasswordAuthenticationFilter = getEmailPasswordAuthenticationFilter();

        http
            .csrf(AbstractHttpConfigurer::disable)      // disable csrf protection for post requests secured via csrf token
            .cors(AbstractHttpConfigurer::disable)
            .headers(headers -> headers
                    .frameOptions(HeadersConfigurer.FrameOptionsConfig::sameOrigin))    // for h2 console
            .authorizeHttpRequests(auth -> auth
                    .requestMatchers("/", "/auth/**", "/images/**", "/css/**", "/js/**").permitAll()
                    .requestMatchers("/api/auth/signup").permitAll()
                    .requestMatchers("/api/auth/jwt/login").permitAll()
                    .requestMatchers("/error").permitAll()
                    .requestMatchers(toH2Console()).permitAll()     // for h2 console
                    .anyRequest().authenticated())      // permit users with USER role
//                .httpBasic(Customizer.withDefaults())       // for login pop up
            .httpBasic(AbstractHttpConfigurer::disable)
            .formLogin(AbstractHttpConfigurer::disable)
            .authenticationProvider(emailPasswordAuthenticationProvider)
            .sessionManagement(manager -> manager
                    .sessionCreationPolicy(SessionCreationPolicy.STATELESS))
//                .formLogin(form -> form
//                        .loginPage("/auth/login")
//                        .loginProcessingUrl("/api/auth/login")
//                        .permitAll())
//                .userDetailsService(userService)    // only sets the local(not global(Authentication Manager)) mechanism for these endpoints only
            .addFilterBefore(
                    jwtTokenAuthenticationFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }

    private EmailPasswordAuthenticationFilter getEmailPasswordAuthenticationFilter() {
        OrRequestMatcher multiplePathMatcher = new OrRequestMatcher(
                new RegexRequestMatcher("/api/auth/login", "POST"),
                new RegexRequestMatcher("/api/design/*", "GET")
        );

//    try making emailpasswordfilter as a bean and set the global auth manager to use the emailpasswordprovider
//            to validate requests caught by this filter for once - then use that provider here
//        no better way is this, because component sets it at Tomcat level outside of spring security
        return new EmailPasswordAuthenticationFilter(multiplePathMatcher, authenticationManager, new ObjectMapper());
    }


}
