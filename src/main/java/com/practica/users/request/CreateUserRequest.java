package com.practica.users.request;


import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.NotNull;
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
public class CreateUserRequest {
    @NotNull
    private String name;
    @NotNull
    private String surname;
    @NotNull
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate date_birth;
    @NotNull
    private Integer role;
    @NotNull
    private Integer type_id;
    @NotNull
    private String uid;
    private Boolean enabled;
}
