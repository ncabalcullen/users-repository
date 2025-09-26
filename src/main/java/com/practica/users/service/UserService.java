package com.practica.users.service;

import com.practica.users.model.UserModel;
import com.practica.users.request.CreateUserRequest;

import java.util.List;

public interface UserService {

    List<UserModel> createUser(List<CreateUserRequest> request);
    UserModel updateUser(CreateUserRequest request, Integer id);
    UserModel deleteUser(Integer id);
    UserModel findUserById(Integer id);
    List<UserModel> findAllUsers();
}
