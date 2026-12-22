package com.example.Dto.service;

import com.example.Dto.dto.*;
import com.example.Dto.entity.Student;
import com.example.Dto.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService
{
    StudentRepository studentRepository;

    @Autowired
    public StudentService(StudentRepository studentRepository)
    {
        this.studentRepository = studentRepository;
    }

    public CreateStudentResponseDto createStudent(CreateStudentRequestDto studentDtoReq)
    {
      Student student = mapToEntity(studentDtoReq); //Database

        student.setCreatedAt(LocalDateTime.now());
        student.setUpdatedAt(LocalDateTime.now());

        Student studentResp = studentRepository.save(student); //it only saves entity

      return mapToDto(studentResp);//frontend
    }

    private Student mapToEntity(CreateStudentRequestDto studentDtoReq)
    {
        Student student = new Student();

        student.setName(studentDtoReq.getName());

        student.setEmail(studentDtoReq.getEmail());
        
        student.setDeleted(false);
        return student;
    }

    private CreateStudentResponseDto mapToDto(Student student)
    {
        CreateStudentResponseDto studentResponseDto = new CreateStudentResponseDto();

        studentResponseDto.setId(student.getId());

        studentResponseDto.setName(student.getName());

        studentResponseDto.setEmail(student.getEmail());

        studentResponseDto.setMessage("Student Saved Successfully");
        
        studentResponseDto.setCreatedAt(student.getCreatedAt());
        studentResponseDto.setUpdatedAt(student.getUpdatedAt());

        return studentResponseDto;
    }

    private UpdateStudentResponseDto mapToUpdateDto(Student student)
    {

      UpdateStudentResponseDto studentResponseDto = new UpdateStudentResponseDto();

      studentResponseDto.setName(student.getName());

      studentResponseDto.setUpdatedAt(student.getUpdatedAt());

      studentResponseDto.setMessage("Student Updated Successfully");

      return studentResponseDto;
    }

    public UpdateStudentResponseDto updateStudent( Long id,  UpdateStudentRequestDto updateDtoReq)
    {
        Optional<Student> exisitingStudent = studentRepository.findByIdAndDeletedIsFalse(id);

        if(exisitingStudent.isEmpty())
        {
            return null;
        }

        Student studentToSave = exisitingStudent.get();

        studentToSave.setName(updateDtoReq.getName()); //only name can be updated

        studentToSave.setUpdatedAt(LocalDateTime.now());

        Student savedStudent = studentRepository.save(studentToSave);

        return mapToUpdateDto(savedStudent);
    }

    public CreateStudentResponseDto getStudent(Long id)
    {
        Student studentResp = studentRepository.getById(id);

        if(studentResp != null)
        {
            return mapToDto(studentResp);
        }
        return null;
    }

    public List<CreateStudentResponseDto> getAllStudents()
    {
          List<Student> studentList = studentRepository.findAll();

          return studentList.stream()
                  .map(this::mapToDto)
                  .toList();
    }
}


