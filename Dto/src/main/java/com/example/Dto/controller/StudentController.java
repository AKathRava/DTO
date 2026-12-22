package com.example.Dto.controller;

import com.example.Dto.dto.*;
import com.example.Dto.entity.Student;
import com.example.Dto.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController
{
    StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService)
    {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<CreateStudentResponseDto> createStudent(@Valid @RequestBody CreateStudentRequestDto studentDtoReq)
    {
        CreateStudentResponseDto s = studentService.createStudent(studentDtoReq);
        return ResponseEntity.ok().body(s);
    }

    @PutMapping("/update")
    public ResponseEntity<UpdateStudentResponseDto> updateStudent(@RequestParam Long id, @RequestBody UpdateStudentRequestDto updateDtoReq)
    {
        UpdateStudentResponseDto s = studentService.updateStudent(id, updateDtoReq);

        if(s == null)
        {
            return ResponseEntity.notFound().build();
        }
        else
        {
            return ResponseEntity.ok(s);
        }
    }

    @GetMapping
    public ResponseEntity<CreateStudentResponseDto> getStudent(@RequestParam Long id)
    {
        CreateStudentResponseDto s = studentService.getStudent(id);

        if(s == null)
        {
            return ResponseEntity.notFound().build();
        }
        else
        {
            return ResponseEntity.ok(s);
        }
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<CreateStudentResponseDto>> getAllStudents()
    {
        List<CreateStudentResponseDto> studentList =studentService.getAllStudents();
        if(studentList == null)
        {
            return ResponseEntity.notFound().build();
        }
        else
        {
            return ResponseEntity.ok(studentList);
        }
    }
}

