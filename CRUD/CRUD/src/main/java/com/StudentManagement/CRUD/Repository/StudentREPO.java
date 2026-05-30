package com.StudentManagement.CRUD.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.StudentManagement.CRUD.Entity.Student;

@Repository
public interface StudentREPO extends JpaRepository<Student, Long> {
    
}
