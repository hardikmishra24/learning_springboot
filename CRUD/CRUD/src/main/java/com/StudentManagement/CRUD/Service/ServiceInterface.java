package com.StudentManagement.CRUD.Service;

import java.util.List;

import com.StudentManagement.CRUD.DTO.StudentDTO;

public interface ServiceInterface {

    List<StudentDTO> getAllStudents();

    StudentDTO createStudent(StudentDTO studentDTO);

}