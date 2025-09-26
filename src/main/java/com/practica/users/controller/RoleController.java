package com.practica.users.controller;

import com.practica.users.model.RoleModel;
import com.practica.users.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@Controller
@RestController
@RequestMapping("/roles")
public class RoleController {

    @Autowired
    private RoleService roleService;

    @GetMapping("/{id}")
    public ResponseEntity<RoleModel> getRole(@Valid @PathVariable("id") Integer id){
        return ResponseEntity.ok(roleService.getRoleById(id));
    }

    @GetMapping("/")
    public ResponseEntity<List<RoleModel>> getAllRoles(){
        return ResponseEntity.ok(roleService.getAllRoles());
    }

}
