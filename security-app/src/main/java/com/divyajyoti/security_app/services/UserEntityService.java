package com.divyajyoti.security_app.services;

import lombok.AllArgsConstructor;
import com.divyajyoti.security_app.dtos.UserRegistrationRequestDto;
import com.divyajyoti.security_app.entities.UserDetailsEntity;
import com.divyajyoti.security_app.repositories.UserEntityRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UserEntityService implements UserDetailsService {

    private PasswordEncoder passwordEncoder;

    private UserEntityRepository userEntityRepository;

    public UserDetailsEntity registerUser(UserRegistrationRequestDto newUserDto) {
        System.out.println("New User to be created: " + newUserDto);
        UserDetailsEntity newUserEntity = new UserDetailsEntity();
        newUserEntity.setUsername(newUserDto.getUserName());
        newUserEntity.setPassword(passwordEncoder.encode(newUserDto.getPassword()));
        //newUserEntity.se
        return userEntityRepository.save(newUserEntity);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        //System.out.println("Getting user details for: " + username);
        //System.out.println("Fetched User: " + fetchedUser);
        return userEntityRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("User does not exist"));
    }

}
