package com.divyajyoti.security_app.utilities;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import com.divyajyoti.security_app.dtos.UserLoginRequestDto;
import com.divyajyoti.security_app.entities.PermissionEntity;
import com.divyajyoti.security_app.entities.UserDetailsEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.filter.OncePerRequestFilter;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.Set;
import java.util.stream.Collectors;

@AllArgsConstructor

public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider jwtTokenProvider;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request
            , HttpServletResponse response
            , FilterChain filterChain)
            throws ServletException, IOException {
        if(request.getServletPath().equals("/login")) {
            filterChain.doFilter(request, response);
            return;
        }
        ObjectMapper objMapper = new ObjectMapper();
        UserLoginRequestDto loginRequestDto = objMapper.readValue(request.getInputStream(), UserLoginRequestDto.class);

        UsernamePasswordAuthenticationToken authToken =
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword());

        Authentication authResult = authenticationManager.authenticate(authToken);

        if(authResult.isAuthenticated()) {
            UserDetailsEntity userDetailsEntity = (UserDetailsEntity) authResult.getDetails();
            Set<String> permissions = userDetailsEntity.getRoles().stream().flatMap(role -> role.getPermissions().stream()).map(PermissionEntity::getName).collect(Collectors.toSet());
            Set<String> roles = userDetailsEntity.getRoles().stream().map(roleEntity -> roleEntity.getName().name()).collect(Collectors.toSet());
            String token = jwtTokenProvider.createAccessToken(userDetailsEntity.getId()
                    , userDetailsEntity.getUsername()
                    , roles
                    , permissions
                    , 1);
            response.setHeader("Authorization", "Bearer" + token);
        }
    }

}
