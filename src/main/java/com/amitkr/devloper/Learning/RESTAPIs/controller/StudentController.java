package com.amitkr.devloper.Learning.RESTAPIs.controller;

import com.amitkr.devloper.Learning.RESTAPIs.DTO.StudentDTO;
import com.amitkr.devloper.Learning.RESTAPIs.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/StudentController")
@RequiredArgsConstructor
public class StudentController {
private final StudentService studentService;


//    @GetMapping("/Student")
//    public List<StudentDTO> getStudent() {
//
//        return studentService.getALLStudents();
//    }
    //for fetting  status and all bod thingf ResponseEntity is used as below
@GetMapping("/Student")
public ResponseEntity<List<StudentDTO>>getStudent() {

//    return ResponseEntity.status(HttpStatus.OK).body(studentService.getALLStudents());
    return ResponseEntity.ok(studentService.getALLStudents());
}

    @GetMapping("/Student/{MyId}")
    public StudentDTO getstudentByid(@PathVariable  int MyId) {
        return studentService.getStudentbyid(MyId);
    }
    // CREATE STUDENT
//    @PostMapping("/create")
//    public StudentDTO createStudent(@RequestBody StudentDTO sd) {
//
//        return studentService.createStudent(sd);
//    }
    @PostMapping("/create")
    public ResponseEntity<StudentDTO> createStudent(@RequestBody @Valid StudentDTO sd) {

        return ResponseEntity.ok(studentService.createStudent(sd));
    }

    @DeleteMapping("/remove/{MyId}")
    public boolean deleteByid(@PathVariable int MyId){

        return studentService.deleteByid(MyId);
    }


    @PutMapping("/update/{MyId}")

    public ResponseEntity<StudentDTO>upadteByID(@PathVariable int MyId,@RequestBody StudentDTO update){
    return ResponseEntity.ok(studentService.updateStudentById(MyId,update));
    }


    @PatchMapping("/patch/{MyId}")
    public ResponseEntity<StudentDTO> patchStudent(
            @PathVariable int MyId,
            @RequestBody StudentDTO update) {

        return ResponseEntity.ok(
                studentService.patchStudentById(MyId, update)
        );
    }
}