package com.StudentManagement.CRUD.Config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class StudentModelMapper {

    @Bean
    public ModelMapper modelMapper() {
        return new ModelMapper();
    }
}