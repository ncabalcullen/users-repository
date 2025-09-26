package com.practica.users.repository;

import com.practica.users.entity.IdType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IdTypeRepository extends JpaRepository<IdType, Integer> {
}
