package com.example.Dto.repository;

import com.example.Dto.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student,Long>
{
    public Optional<Student> findByIdAndDeletedIsFalse( Long id);
}
