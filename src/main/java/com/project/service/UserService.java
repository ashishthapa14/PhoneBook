package com.project.service;

import com.project.dto.UsersDTO;
import com.project.exception.UserException;

public interface UserService {
        UsersDTO registerUser(UsersDTO usersDTO) throws UserException;
    UsersDTO getUsersById(Integer userId) throws UserException;
}   
