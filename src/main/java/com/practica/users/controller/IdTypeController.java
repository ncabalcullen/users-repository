package com.practica.users.controller;

import com.practica.users.model.IdTypeModel;
import com.practica.users.service.IdTypeService;
import org.apache.coyote.Request;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@Controller
@RequestMapping("/idTypes")
public class IdTypeController {

    @Autowired
    private IdTypeService idTypeService;

    @GetMapping("")
    public ResponseEntity<List<IdTypeModel>> getAllIdTypes(){
        return ResponseEntity.ok(idTypeService.getAllIdTypes());
    }
}
