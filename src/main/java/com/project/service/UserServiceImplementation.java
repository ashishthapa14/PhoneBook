package com.project.service;

import com.project.dto.UsersDTO;
import com.project.exception.UserErrorCode;
import com.project.exception.UserException;
import com.project.mapper.UserMapper;
import com.project.model.Role;
import com.project.model.Users;
import com.project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service(value = "userService")
public class UserServiceImplementation implements UserService, UserDetailsService { //Task is to customize UserDetailsService

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImplementation(UserRepository userRepository, @Lazy PasswordEncoder passwordEncoder){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UsersDTO registerUser(UsersDTO usersDTO) throws UserException  {
        usersDTO.setRole(Role.USER); //need to check

        Optional<Users> userOptional = userRepository.findByEmail(usersDTO.getEmail());
        if(userOptional.isPresent()) throw new UserException(UserErrorCode.DUPLICATE_EMAIL);

        usersDTO.setPassword(passwordEncoder.encode(usersDTO.getPassword()));

        Users user = UserMapper.INSTANCE.usersDTOToUsers(usersDTO);
        user = userRepository.save(user);
        return UserMapper.INSTANCE.usersToUsersDTO(user);
    }

    @Override
    public UsersDTO getUsersById(Integer userId) throws UserException {
        Users user = userRepository.findById(userId).orElseThrow(() -> new UserException(UserErrorCode.USER_NOT_FOUND));
        return UserMapper.INSTANCE.usersToUsersDTO(user);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("User not found"));
    }
}
