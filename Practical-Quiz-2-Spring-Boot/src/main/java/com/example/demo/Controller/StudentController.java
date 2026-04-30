package com.example.demo.Controller;


import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Student;
import com.example.demo.Service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor

public class StudentController {

    private final StudentService studentService ;

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Student>> getAllStudents ( ){
        return ResponseEntity.status(200).body(studentService.getAllStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addStudent(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message) );
        }
        studentService.addStudent(student);
        return ResponseEntity.status(200).body(new ApiResponse("Student Added Successfully "));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateStudent(@PathVariable String id , @RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message) );
        }
        boolean result = studentService.updateStudent(id,student);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Student updated successfully "));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student with id  "+id+" not found"));

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteStudent(@PathVariable String id){
        boolean result = studentService.deleteStudent(id);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("student deleted successfully "));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student with id  "+id+" not found"));

    }

    @GetMapping("/get/student-by-name/{name}")
    public ResponseEntity<?> getStudentByName(@PathVariable String name){
        Student studentFound = studentService.getStudentByName(name);
        if(studentFound != null){
            return ResponseEntity.status(200).body(studentService.getStudentByName(name));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Student with name  "+name+" not found"));
    }

    @GetMapping("/get/students-in-same-major/{major}")
    public ResponseEntity<?> getStudentsInSameMajor(@PathVariable String major){
        if(studentService.getStudentsInSameMajor(major).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("not found any student in this major "+ major));
        }
        return ResponseEntity.status(200).body(studentService.getStudentsInSameMajor(major));

    }
}
