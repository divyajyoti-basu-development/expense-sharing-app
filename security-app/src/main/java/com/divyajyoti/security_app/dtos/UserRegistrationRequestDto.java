package com.divyajyoti.security_app.dtos;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

import java.util.List;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Data
public class UserRegistrationRequestDto {

    @Data
    @AllArgsConstructor
    private static class UserRoles {
        String roleName;
        List<String> permission;
    }

    @JsonProperty("username")
    private String userName;

    private String password;

    private Set<UserRoles> roles;

}
