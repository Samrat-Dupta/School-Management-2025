package com.simpleproject.school_management.controller;

import com.simpleproject.school_management.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/student/api")
public class StudentController {
    //here we are using hashing for database operations(CRUD)
    HashMap<Integer, Student> studentDB = new HashMap<>();

    @PostMapping("/save")
    public String saveStudent(@RequestBody Student studentRequest){
        //Take studentRequest and add it inside hashmap
        studentDB.put(studentRequest.getStudentId(), studentRequest);
        return "Student id added successfully";
    }
    @GetMapping("/findAll")
    public HashMap<Integer, Student> getAllStudent(){
        return studentDB;
    }

    @GetMapping("/find/{Studentid}")
    //@PathVariable - input is sent in the url path(endpoint)
    public Student getStudentById(@PathVariable("Studentid") int studentId){
        Student student = studentDB.get(studentId);
        return student;
    }

    //@RequestParam - it take the input in the form of a request parameter as a query
    @GetMapping("/findByName")
    public Student getStudentByName(@RequestParam("name") String name){
        for(Student student : studentDB.values()){
            if(student.getName().equals(name)){
                return student;
            }
        }
        return null;
    }

    @GetMapping("/findByGrade")
    public List<Student> getStudentByGrade(@RequestParam("grade") String grade){
        List<Student> studentList = new ArrayList<>();
        for(Student student : studentDB.values()){
            if(student.getGrade().equals(grade)){
                studentList.add(student);
            }
        }
        return studentList;
    }

    @GetMapping("/findByNameAndGrade")
    public List<Student> getStudentByGrade(@RequestParam("name") String naem, @RequestParam("grade") String grade){
        List<Student> studentList = new ArrayList<>();
        for(Student student : studentDB.values()){
            if(student.getName().equals(naem) && student.getGrade().equals(grade)){
                studentList.add(student);
            }
        }
        return studentList;
    }

    @DeleteMapping("/delete/{studentid}")
    public String deleteStudentById(@PathVariable("studentid") int studentId){
        studentDB.remove(studentId);
        return "Student id with " + studentId+" got deleted ";
    }

    @PutMapping("/update/{studentid}")
    public String updateStudent(@PathVariable("studentid") int studentId, @RequestBody Student studentRequest){
        //find the student details with the id
        //if student present update the result
        //else not update
        Student student = studentDB.get(studentId);
        if(student!= null){
            studentDB.put(studentId, studentRequest);
            return "student updated successfully";
        } else{
            return "student not found cannot update";
        }
    }
}
