package com.shopsphere.user.service;

import com.shopsphere.common.exception.DuplicateResourceException;
import com.shopsphere.user.dto.SignUpDto;
import com.shopsphere.user.dto.UserDto;
import com.shopsphere.user.entities.User;
import com.shopsphere.user.entities.enums.Role;
import com.shopsphere.user.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;

    public UserDto signUpDto(SignUpDto signUpDto) {

        if(userRepository.findByEmail(signUpDto.getEmail()).isPresent()) {
            throw new DuplicateResourceException("DUPLICATE_EMAIL","An account with this email already exists");
        }

        User user=modelMapper.map(signUpDto, User.class);
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setRoles(Set.of(Role.CUSTOMER));

        User savedUser=userRepository.save(user);
        log.info("User saved with id {}",savedUser.getId());

        return modelMapper.map(savedUser, UserDto.class);

    }
}
