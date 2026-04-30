package com.example.demo.Controller;

import com.example.demo.Api.ApiResponse;
import com.example.demo.Model.Teacher;
import com.example.demo.Service.TeacherService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.security.interfaces.RSAKey;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/get")
    public ResponseEntity<ArrayList<Teacher>> getAllTeachers(){
        return ResponseEntity.status(200).body(teacherService.getAllTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<ApiResponse> addTeacher (@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        teacherService.addTeacher(teacher);
        return ResponseEntity.status(200).body(new ApiResponse("Teacher Added successfully "));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<ApiResponse> updateTeacher (@PathVariable String id , @RequestBody @Valid Teacher teacher, Errors errors){
        boolean result = teacherService.updateTeacher(id,teacher);
        if(result) {
        return ResponseEntity.status(200).body(new ApiResponse("Teacher updated successfully "));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Teacher with the id "+id+" not found"));
        }

        @DeleteMapping("/delete/{id}")
    public ResponseEntity<ApiResponse> deleteTeacher(@PathVariable String id ) {
        boolean result = teacherService.deleteTeacher(id);
        if(result){
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted successfully"));
        }
    return ResponseEntity.status(404).body(new ApiResponse("Teacher with this id "+id+" not found"));
    }

    @GetMapping("/get/teacher-by-id/{id}")
    public ResponseEntity<?> getTeacherById ( @PathVariable String id){
        if(teacherService.getTeacherById(id) != null){
            return ResponseEntity.status(200).body(teacherService.getTeacherById(id));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Teacher with this id "+id+" not found"));
    }

    @GetMapping("/get/teacher-based-salary/{salary}")
    public ResponseEntity<?> getTeachersBsedSalary(@PathVariable double salary){
        if(teacherService.getTeachersBasedSalary(salary).isEmpty()){
            return ResponseEntity.status(404).body(new ApiResponse("not found any Teacher have this salary "+ salary+" or above "));

        }
        return ResponseEntity.status(200).body(teacherService.getTeachersBasedSalary(salary));
    }
    }

