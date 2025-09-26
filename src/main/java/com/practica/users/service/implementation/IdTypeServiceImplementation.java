package com.practica.users.service.implementation;

import com.practica.users.entity.IdType;
import com.practica.users.model.IdTypeModel;
import com.practica.users.repository.IdTypeRepository;
import com.practica.users.service.IdTypeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IdTypeServiceImplementation implements IdTypeService {

    @Autowired
    private IdTypeRepository idTypeRepository;

    @Override
    public IdTypeModel getIdType(Integer id){
        IdType idTypeEntity = idTypeRepository.findById(id).orElseThrow(()-> new RuntimeException("Tipo de ID no encontrado"));
        return mapTypeIdEntityToModel(idTypeEntity);
    }
    @Override
    public List<IdTypeModel> getAllIdTypes(){
        return idTypeRepository.findAll().stream().map(this::mapTypeIdEntityToModel).toList();
    }


    private IdTypeModel mapTypeIdEntityToModel(IdType idTypeEntity) {
        return IdTypeModel.builder()
                .id(idTypeEntity.getId())
                .name(idTypeEntity.getName())
                .build();

    }

}
