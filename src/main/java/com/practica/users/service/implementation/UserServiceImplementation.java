package com.practica.users.service.implementation;

import com.practica.users.entity.IdType;
import com.practica.users.entity.Role;
import com.practica.users.entity.User;
import com.practica.users.model.UserModel;
import com.practica.users.repository.IdTypeRepository;
import com.practica.users.repository.RolesRepository;
import com.practica.users.repository.UserRepository;
import com.practica.users.request.CreateUserRequest;
import com.practica.users.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImplementation implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private IdTypeRepository idTypeRepository;
    @Autowired
    private RolesRepository rolesRepository;

    public List<UserModel> createUser(List<CreateUserRequest> request) {
        var usersToCreate = request.stream().map(this::mapRequestUserToEntityUser).toList();
        List<User> savedEntities = userRepository.saveAll(usersToCreate);

        return savedEntities.stream().map(this::mapEntityUserToModelUser).toList();

    }

    @Override
    public UserModel updateUser(CreateUserRequest request, Integer id) {
        User userToUpdate = userRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontrò el usuario"));
        if (request.getName() != null){ userToUpdate.setName(request.getName());}
        if (request.getSurname() != null){userToUpdate.setSurname(request.getSurname());}
        if (request.getUid() != null){userToUpdate.setUid(request.getUid());}
        if (request.getDate_birth() != null){userToUpdate.setDate_birth(request.getDate_birth());}
        IdType newIdType = idTypeRepository.findById(request.getType_id()).orElseThrow(()->new RuntimeException("No se encontrò el tipo de id"));
        if (request.getType_id() != null){userToUpdate.setType_id(newIdType);}
        Role newUserRole = rolesRepository.findById(request.getRole()).orElseThrow(()->new RuntimeException("No se encontrò el rol"));
        if (request.getRole() != null){userToUpdate.setRole(newUserRole);}
        if (request.getEnabled() != null){userToUpdate.setEnabled(request.getEnabled());}

        User userUpdated = userRepository.save(userToUpdate);

        return mapEntityUserToModelUser(userUpdated);
    }

    @Override
    public UserModel deleteUser(Integer id) {
        User userToDelete = userRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontrò el usuario"));
        userRepository.delete(userToDelete);

        return mapEntityUserToModelUser(userToDelete);
    }

    @Override
    public UserModel findUserById(Integer id) {

        return mapEntityUserToModelUser(userRepository.findById(id).orElseThrow(()->new RuntimeException("No se encontrò el usuario")));
    }

    @Override
    public List<UserModel> findAllUsers() {
        List<User> users = userRepository.findAll().stream().toList();
        return users.stream().map(this::mapEntityUserToModelUser).toList();
    }

    private User mapRequestUserToEntityUser(CreateUserRequest request) {
        IdType idType = idTypeRepository.findById(request.getType_id()).orElseThrow(() -> new RuntimeException("No se encontrò el idType"));
        Role role = rolesRepository.findById(request.getRole()).orElseThrow(()->new RuntimeException("No se encontrò el rol"));
        return User.builder()
                .name(request.getName())
                .surname(request.getSurname())
                .date_birth(request.getDate_birth())
                .type_id(idType)
                .role(role)
                .enabled(true)
                .uid(request.getUid())
                .build();
    }

    private UserModel mapEntityUserToModelUser(User user) {

        return UserModel.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .date_birth(user.getDate_birth())
                .role(user.getRole().getName())
                .uid(user.getUid())
                .enabled(user.getEnabled())
                .type_id(user.getType_id().getName())
                .createdAt(user.getCreatedAt())
                .updatedAt(user.getUpdatedAt())
                .build();
    }

}
