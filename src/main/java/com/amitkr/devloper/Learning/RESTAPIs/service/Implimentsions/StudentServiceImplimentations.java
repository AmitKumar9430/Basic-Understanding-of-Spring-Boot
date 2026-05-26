package com.amitkr.devloper.Learning.RESTAPIs.service.Implimentsions;

import com.amitkr.devloper.Learning.RESTAPIs.DTO.StudentDTO;
import com.amitkr.devloper.Learning.RESTAPIs.Entity.Student;
import com.amitkr.devloper.Learning.RESTAPIs.Repository.StudentRepository;
import com.amitkr.devloper.Learning.RESTAPIs.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.modelmapper.ModelMapper;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImplimentations implements StudentService {

    // this class talks to repository/persistence layer
    private final StudentRepository studentRepository;//if we forhet to write final keyword there will not be injectio as aftyer it become requieed Args
    private final ModelMapper modelMapper; //model mapper bean will be injected here

    @Override
    public List<StudentDTO> getALLStudents() {

        List<Student> students = studentRepository.findAll();

        List<StudentDTO> studentDTOList = students.stream()
                .map(student -> new StudentDTO(
                        student.getId(),
                        student.getName(),
                        student.getEmail()
                ))
                .toList();

        return studentDTOList;
    }
    @Override
    public StudentDTO createStudent(StudentDTO studentDTO) {

        Student student = new Student();

        student.setName(studentDTO.getName());
        student.setEmail(studentDTO.getEmail());

        Student savedStudent = studentRepository.save(student);

        return new StudentDTO(
                savedStudent.getId(),
                savedStudent.getName(),
                savedStudent.getEmail()
        );
    }
//    @Override
//    public StudentDTO getStudentbyid(int myId){
//        Student st=studentRepository.getReferenceById(myId);
//        return new StudentDTO(
//                st.getId(),
//                st.getName(),
//                st.getEmail()
//        );
//    }

    //2nd method using model mapper
     @Override
        public StudentDTO getStudentbyid(int myId){
            Student st=studentRepository.getReferenceById(myId);
              return modelMapper.map(st,StudentDTO.class);
        }
    @Override
    public boolean deleteByid(int myId) {

        if (studentRepository.existsById(myId)) {

            studentRepository.deleteById(myId);

            return true;
        }
        return false;
    }

//    @Override
//    public @Nullable StudentDTO updateStudentById(int myId, StudentDTO update) {
//        Student student = studentRepository.findById(myId)
//                .orElseThrow(() -> new RuntimeException("Student not found"));
//         modelMapper.map(update, student); //what os ever in upadte that will upadte in student(database entyty)
//        student= studentRepository.save(student);
//        return  modelMapper.map(student,StudentDTO.class);
//    }
public StudentDTO updateStudentById(int myId, StudentDTO update) {

    Student student = studentRepository.findById(myId)
            .orElseThrow(() -> new RuntimeException("Student not found"));

    student.setName(update.getName());
    student.setName(update.getEmail());

    Student savedStudent = studentRepository.save(student);

    return modelMapper.map(savedStudent, StudentDTO.class);
}
    @Override
    public StudentDTO patchStudentById(int myId, StudentDTO update) {

        Student student = studentRepository.findById(myId)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (update.getName() != null) {
            student.setName(update.getName());
        }

        if (update.getEmail() != null) {
            student.setEmail(update.getEmail());
        }

        student = studentRepository.save(student);

        return modelMapper.map(student, StudentDTO.class);
    }
}