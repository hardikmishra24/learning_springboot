package com.StudentManagement.CRUD.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import com.StudentManagement.CRUD.DTO.StudentDTO;
import com.StudentManagement.CRUD.Entity.Student;
import com.StudentManagement.CRUD.Repository.StudentREPO;

@Service
public class ServiceImpl implements ServiceInterface {

    private final StudentREPO studentRepo;
    private final ModelMapper modelMapper;

    public ServiceImpl(StudentREPO studentRepo, ModelMapper modelMapper) {
        this.studentRepo = studentRepo;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDTO> getAllStudents() {

        List<Student> students = studentRepo.findAll();

        return students.stream()
                .map(student -> modelMapper.map(student, StudentDTO.class))
                .collect(Collectors.toList());
    }

   @Override
public StudentDTO createStudent(StudentDTO studentDTO) {

    Student student =
            modelMapper.map(studentDTO, Student.class);

    Student savedStudent =
            studentRepo.save(student);

    return modelMapper.map(savedStudent, StudentDTO.class);
}
}