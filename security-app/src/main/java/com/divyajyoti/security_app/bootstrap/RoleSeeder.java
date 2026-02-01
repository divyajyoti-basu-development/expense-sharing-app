package com.divyajyoti.security_app.bootstrap;

import lombok.AllArgsConstructor;
import com.divyajyoti.security_app.entities.RoleEntity;
import com.divyajyoti.security_app.repositories.RoleRepository;
import com.divyajyoti.security_app.utilities.RoleEnum;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Map;
import java.util.Optional;

@Component
@AllArgsConstructor
public class RoleSeeder implements ApplicationListener<ContextRefreshedEvent> {

    private RoleRepository roleRepository;

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        RoleEnum[] roleNames = new RoleEnum[] {RoleEnum.OWNER, RoleEnum.ADMIN, RoleEnum.USER};
        Map<RoleEnum, String> roleDescriptionMap = Map.of(
                RoleEnum.USER, "can access the authenticated user details for Default user",
                RoleEnum.ADMIN, "can access authenticated user details and list all users for administrator",
                RoleEnum.OWNER, "has access to all endpoints, including creating an administrator for owner"
        );
        Arrays.stream(roleNames).forEach((roleName) -> {
            Optional<RoleEntity> optionalRole = roleRepository.findByName(roleName);
            optionalRole.ifPresentOrElse((roleEntity) -> {}, () -> {
                RoleEntity roleToCreate = new RoleEntity();
                roleToCreate.setName(roleName);
                roleToCreate.setDescription(roleDescriptionMap.get(roleName));
                roleRepository.save(roleToCreate);
            });
        });
    }

}
