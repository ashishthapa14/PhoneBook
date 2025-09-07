package com.project.service;

import com.project.dto.UsersDTO;
import com.project.exception.UserErrorCode;
import com.project.exception.UserException;
import com.project.model.Users;
import com.project.repository.UserRepository;
import com.project.dto.LoginResponse;
import lombok.RequiredArgsConstructor;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationServiceImplementation implements AuthenticationService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final JwtService jwtService;
    // This helps check the user's login details and, if correct, gives them access with the right permissions.
    private final AuthenticationManager authenticationManager;

    @Override //saving encoding password
    public String register(UsersDTO usersDTO) throws UserException {
        usersDTO = userService.registerUser(usersDTO);
        return usersDTO.getName() + "registered successfully";
    }

    @Override
    public LoginResponse login(UsersDTO usersDTO) throws UserException{
        authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(usersDTO.getEmail(), usersDTO.getPassword()));
        Users user = userRepository.findByEmail(usersDTO.getEmail()).orElseThrow(() -> new UserException(UserErrorCode.DUPLICATE_EMAIL));
        String jwtToken = jwtService.generateToken(user);
        return LoginResponse.builder().token(jwtToken).build();
    }
}
