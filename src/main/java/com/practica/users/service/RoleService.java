package com.practica.users.service;

import com.practica.users.model.RoleModel;

import java.util.List;


public interface RoleService {

    RoleModel getRoleById(Integer id);
    List<RoleModel> getAllRoles();
}
