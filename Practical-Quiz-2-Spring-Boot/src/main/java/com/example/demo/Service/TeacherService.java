package com.example.demo.Service;

import com.example.demo.Model.Student;
import com.example.demo.Model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class TeacherService {

    ArrayList<Teacher> teachers = new ArrayList<>();

    public ArrayList<Teacher> getAllTeachers (){
        return teachers;
    }

   public void addTeacher(Teacher teacher){
        teachers.add(teacher);
   }

   public boolean updateTeacher ( String id , Teacher teacher){
       for (int i = 0; i < teachers.size(); i++) {
           if(teachers.get(i).getID().equals(id)){
               teachers.set(i,teacher);
               return true;
           }
       }
       return false;

   }


   public boolean deleteTeacher (String id){
       for (int i = 0; i < teachers.size(); i++) {
           if(teachers.get(i).getID().equals(id)){
               teachers.remove(i);
               return true;
           }
       }
       return false;
   }
   public Teacher getTeacherById ( String id){
       for (int i = 0; i < teachers.size(); i++) {
           if(teachers.get(i).getID().equals(id)){
               return teachers.get(i);
           }
       }
       return null;
   }
    public ArrayList<Teacher> getTeachersBasedSalary (double salary){
        ArrayList<Teacher> teachersBasedSalary = new ArrayList<>();
        for ( Teacher t :  teachers) {
            if(t.getSalary() >= salary){
                teachersBasedSalary.add(t);

            }
        }
        return teachersBasedSalary;
    }
}
