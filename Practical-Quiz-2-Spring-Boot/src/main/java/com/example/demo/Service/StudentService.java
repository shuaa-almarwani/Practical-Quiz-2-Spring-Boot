package com.example.demo.Service;

import com.example.demo.Model.Student;
import org.hibernate.validator.constraintvalidators.RegexpURLValidator;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class StudentService {


    ArrayList<Student> students = new ArrayList<>();



    public ArrayList<Student > getAllStudents (){
        return students;
    }

    public void addStudent ( Student student){
        students.add(student);
    }

    public boolean updateStudent(String id, Student student){
        for(int i = 0 ; i < students.size();i++){
            if(students.get(i).getID().equals(id)){
                students.set(i,student);
                return true;
            }
        }
        return false;
    }

    public boolean deleteStudent(String id){
        for (int i = 0 ; i < students.size(); i++) {
           if(students.get(i).getID().equals(id)) {
              students.remove(i);
               return true;
           }
        }
        return false;
    }


    public Student getStudentByName (String name){
        for (Student s : students) {
           if(s.getName().equalsIgnoreCase(name)) {
               return s;
           }
        }
        return null;
    }


    public ArrayList<Student> getStudentsInSameMajor(String major){
        ArrayList<Student> studentsInSameMajor = new ArrayList<>();
        for (Student s : students) {
          if (s.getMajor().equalsIgnoreCase(major)) {
            studentsInSameMajor.add(s);
          }
        }
        return studentsInSameMajor;
    }
}
