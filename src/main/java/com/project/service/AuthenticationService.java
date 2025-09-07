package com.project.service;

import com.project.dto.LoginResponse;
import com.project.dto.UsersDTO;
import com.project.exception.UserException;

public interface AuthenticationService {
    String register(UsersDTO usersDTO) throws UserException;
    LoginResponse login(UsersDTO usersDTO) throws UserException;
}
