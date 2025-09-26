package com.practica.users.model;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserModel {
    private Integer id;
    private String name;
    private String surname;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate date_birth;
    private String type_id;
    private String role;
    private String uid;
    private Boolean enabled;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
