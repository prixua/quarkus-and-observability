package com.example.security;

import com.example.service.JwtService;
import io.jsonwebtoken.Claims;
import io.quarkus.security.identity.AuthenticationRequestContext;
import io.quarkus.security.identity.IdentityProvider;
import io.quarkus.security.identity.SecurityIdentity;
import io.quarkus.security.identity.request.TokenAuthenticationRequest;
import io.quarkus.security.runtime.QuarkusSecurityIdentity;
import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@ApplicationScoped
public class JwtIdentityProvider implements IdentityProvider<TokenAuthenticationRequest> {

    @Inject
    JwtService jwtService;

    @Override
    public Class<TokenAuthenticationRequest> getRequestType() {
        return TokenAuthenticationRequest.class;
    }

    @Override
    public Uni<SecurityIdentity> authenticate(TokenAuthenticationRequest request, AuthenticationRequestContext context) {
        String token = request.getToken().getToken();

        Optional<SecurityIdentity> identity = jwtService.validateTokenAndGetClaims(token)
                .map(claims -> {
                    String username = claims.getSubject();
                    
                    @SuppressWarnings("unchecked")
                    List<String> rolesList = (List<String>) claims.get("groups");
                    Set<String> roles = new HashSet<>(rolesList);

                    return QuarkusSecurityIdentity.builder()
                            .setPrincipal(() -> username)
                            .addRoles(roles)
                            .build();
                });

        return Uni.createFrom().optional(identity);
    }
}
