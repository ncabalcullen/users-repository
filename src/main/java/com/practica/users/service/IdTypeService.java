package com.practica.users.service;

import com.practica.users.model.IdTypeModel;
import com.practica.users.repository.IdTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

public interface IdTypeService {

    IdTypeModel getIdType(Integer id);
    List<IdTypeModel> getAllIdTypes();
}
