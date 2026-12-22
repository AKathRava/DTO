package com.example.Dto.dto;

public class UpdateStudentRequestDto
{
    private String name;
    //only can update name not email and id


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
