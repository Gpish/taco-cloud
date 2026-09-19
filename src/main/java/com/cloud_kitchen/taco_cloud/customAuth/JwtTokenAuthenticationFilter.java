package com.cloud_kitchen.taco_cloud.customAuth;

import com.cloud_kitchen.taco_cloud.services.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;

@Component
public class JwtTokenAuthenticationFilter extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtTokenAuthenticationFilter(JwtService jwtService) {
        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        /**
         * 1. Extract token from http request
         * 2. Validate token
         * 3. Create Authentication token
         * 4. Set Security Context with authenticate Authentication token
         * 5. Continue
         */

        String token = request.getHeader("Authorization");
//        String token = authorizationHeader.replace("Bearer ", "");

        if (token == null || token.isEmpty()) {
            filterChain.doFilter(request, response);
            return;
        }

        if (!jwtService.validateToken(token)) {
//            throw new RuntimeException("Invalid token");
            filterChain.doFilter(request, response);
        }

//        String email = jwtService.extractEmail(token);

        List<GrantedAuthority> grantedAuthorities = List.of(
                new SimpleGrantedAuthority("ROLE_USER")
        );

        EmailPasswordAuthenticationToken authenticatedEmailPasswordAuthenticationToken =
                new EmailPasswordAuthenticationToken("ivan.gupta@gmail.com", grantedAuthorities);

        SecurityContext securityContext =  SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authenticatedEmailPasswordAuthenticationToken);
        SecurityContextHolder.setContext(securityContext);

        filterChain.doFilter(request, response);
    }
}
