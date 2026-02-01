package com.divyajyoti.security_app.rests.controllers;

import com.divyajyoti.security_app.dtos.UserRegistrationRequestDto;
import com.divyajyoti.security_app.entities.UserDetailsEntity;
import com.divyajyoti.security_app.services.UserEntityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "/auth")
public class AuthController {

    private UserEntityService userEntityService;

    public AuthController(UserEntityService userEntityService) {
        this.userEntityService = userEntityService;
    }

    @PutMapping(value = "/register")
    public ResponseEntity<?> registerUser(@RequestBody UserRegistrationRequestDto newUserDto) {
        UserDetailsEntity newRegisteredUser = userEntityService.registerUser(newUserDto);
        Map<String, String> successfulRegistrationResponse = new HashMap<>();
        successfulRegistrationResponse.put("status", "Registration Successful!");
        successfulRegistrationResponse.put("user-id", String.valueOf(newRegisteredUser.getId()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(newRegisteredUser.getId())
                .toUri();
        return ResponseEntity.created(location).body(successfulRegistrationResponse);
    }

    @GetMapping(value = "/test-get")
    public ResponseEntity<?> getTestValue() {
        return ResponseEntity.ok("TEST-SUCCESSFUL");
    }

}
