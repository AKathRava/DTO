package com.example.Dto.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
import org.antlr.v4.runtime.misc.NotNull;

public class CreateStudentRequestDto {


    @NotNull
    private Long id;

    @Size(min = 3, max = 50,message = "name should be atleast 3 letters")
    private String name;

    @Email
    private String email;

    public CreateStudentRequestDto() {
    }
    public CreateStudentRequestDto(Long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
}
