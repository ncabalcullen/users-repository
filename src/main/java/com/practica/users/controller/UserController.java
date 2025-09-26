package com.practica.users.controller;

import com.practica.users.entity.User;
import com.practica.users.model.UserModel;
import com.practica.users.request.CreateUserRequest;
import com.practica.users.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("")
    public ResponseEntity<List<UserModel>> createUsers (@Valid @RequestBody List<CreateUserRequest> request){
        return ResponseEntity.ok(userService.createUser(request));

    }

    @PutMapping("/{id}")
    public ResponseEntity<UserModel> updateUser(@Valid @PathVariable(name = "id") Integer id, @Valid @RequestBody CreateUserRequest request){
        return ResponseEntity.ok(userService.updateUser(request, id));

    }

    @GetMapping("/{id}")
    public ResponseEntity<UserModel> getUser(@PathVariable(name = "id") Integer id){
        return ResponseEntity.ok(userService.findUserById(id));
    }

    @GetMapping("")
    public ResponseEntity<List<UserModel>> getAllUsers(){
        return ResponseEntity.ok(userService.findAllUsers());
    }
}
