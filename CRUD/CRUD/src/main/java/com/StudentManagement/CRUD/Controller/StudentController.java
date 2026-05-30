package com.StudentManagement.CRUD.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.StudentManagement.CRUD.DTO.StudentDTO;
import com.StudentManagement.CRUD.Service.ServiceInterface;

@RestController
public class StudentController {

    private final ServiceInterface service;
//here service is A variable that can point to ANY object implementing ServiceInterface and here the obj. is the service class
    public StudentController(ServiceInterface service) {
        this.service = service;
    }

    @GetMapping("/students")
    public List<StudentDTO> getAllStudents() {
        return service.getAllStudents();
    }

    
    @PostMapping("/students")
      public StudentDTO createStudent(
        @RequestBody StudentDTO studentDTO) {

    return service.createStudent(studentDTO);
}
}