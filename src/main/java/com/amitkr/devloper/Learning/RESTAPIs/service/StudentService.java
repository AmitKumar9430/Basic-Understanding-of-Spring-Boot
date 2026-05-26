package com.amitkr.devloper.Learning.RESTAPIs.service;

import com.amitkr.devloper.Learning.RESTAPIs.DTO.StudentDTO;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface StudentService {

    List<StudentDTO>getALLStudents();

    StudentDTO createStudent(StudentDTO sd);

    StudentDTO getStudentbyid(int myId);

    boolean deleteByid(int myId);


    @Nullable StudentDTO updateStudentById(int myId, StudentDTO update);

    @Nullable StudentDTO patchStudentById(int myId, StudentDTO update);
}
