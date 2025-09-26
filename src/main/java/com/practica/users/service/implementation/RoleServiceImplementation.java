package com.practica.users.service.implementation;

import com.practica.users.entity.Role;
import com.practica.users.model.RoleModel;
import com.practica.users.repository.RolesRepository;
import com.practica.users.service.RoleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RoleServiceImplementation implements RoleService {

    @Autowired
    private RolesRepository rolesRepository;

    @Override
    public RoleModel getRoleById(Integer id) {
        var roleEntity = rolesRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontrò el rol"));
        return mapRoleEntityToModel(roleEntity);
    }

    @Override
    public List<RoleModel> getAllRoles() {
        return rolesRepository.findAll().stream().map(this::mapRoleEntityToModel).toList();
    }

    private RoleModel mapRoleEntityToModel(Role roleEntity) {
        return RoleModel.builder()
                .id(roleEntity.getId())
                .name(roleEntity.getName())
                .build();
    }

}
