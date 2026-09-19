package com.cloud_kitchen.taco_cloud.customAuth;

import com.cloud_kitchen.taco_cloud.dtos.LoginRequestDto;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.AbstractAuthenticationProcessingFilter;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;
import org.springframework.security.web.util.matcher.AndRequestMatcher;
import org.springframework.security.web.util.matcher.RequestMatcher;
import org.springframework.stereotype.Component;
import org.springframework.util.AntPathMatcher;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;

//@Component (if not a global filter(Tomcat level) then not a component)
public class EmailPasswordAuthenticationFilter extends AbstractAuthenticationProcessingFilter {

    private final ObjectMapper objectMapper;
    private final AuthenticationManager authenticationManager;

    public EmailPasswordAuthenticationFilter(RequestMatcher requiresAuthenticationRequestMatcher,
                                             AuthenticationManager authenticationManager,
                                             ObjectMapper objectMapper
    ) {
        super(requiresAuthenticationRequestMatcher, authenticationManager);
        this.objectMapper = objectMapper;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public @Nullable Authentication attemptAuthentication(
            HttpServletRequest request,
            HttpServletResponse response
    ) throws AuthenticationException, IOException, ServletException {

        LoginRequestDto loginRequestDto = objectMapper
                .readValue(
                        request.getInputStream(),
                        LoginRequestDto.class
                );

        String email = loginRequestDto.email();
        String password = loginRequestDto.password();

        if (email == null || email.isBlank()) {
            throw new BadCredentialsException("Email is blank");
        }

        if (password == null || password.isBlank()) {
            throw new BadCredentialsException("Password is blank");
        }

        EmailPasswordAuthenticationToken unauthenticatedEmailPasswordAuthenticationToken =
                new EmailPasswordAuthenticationToken(email, password);

//        custom provider called from here
        Authentication authenticatedEmailPasswordAuthenticationToken =
                authenticationManager.authenticate(unauthenticatedEmailPasswordAuthenticationToken);

        System.out.println("Authenticated token is " + authenticatedEmailPasswordAuthenticationToken);

        return authenticatedEmailPasswordAuthenticationToken;
    }
}
