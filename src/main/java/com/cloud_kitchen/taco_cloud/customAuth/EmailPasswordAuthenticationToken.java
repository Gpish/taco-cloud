package com.cloud_kitchen.taco_cloud.customAuth;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

public class EmailPasswordAuthenticationToken extends AbstractAuthenticationToken {

    private final Object principal;
    private Object credentials;

    public EmailPasswordAuthenticationToken(String email, String password) {
        super((Collection<? extends GrantedAuthority>) null);
        this.principal = email;
        this.credentials = password;
        super.setAuthenticated(false);
    }

    public EmailPasswordAuthenticationToken(
            Object principal,
            @Nullable Collection<? extends GrantedAuthority> authorities
    ) {
        super(authorities);
        this.principal = principal;
        this.credentials = null;
        super.setAuthenticated(true);
    }

    @Override
    public @Nullable Object getCredentials() {
        return credentials;
    }

    @Override
    public @Nullable Object getPrincipal() {
        return principal;
    }


    @Override
    public void setAuthenticated(boolean authenticated) {
        if (authenticated) {
            throw new IllegalArgumentException(
                    "Cannot use this method to authenticate this token. " +
                    "Use the authenticated constructor instead"
            );
        }

        super.setAuthenticated(false);
    }
}
