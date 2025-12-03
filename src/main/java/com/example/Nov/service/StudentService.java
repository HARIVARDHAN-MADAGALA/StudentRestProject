package com.example.Nov.service;

import com.example.Nov.dto.DepartmentDto;
import com.example.Nov.dto.StudentDto;
import com.example.Nov.entity.Department;
import com.example.Nov.entity.Student;
import com.example.Nov.repository.DepartmentRepository;
import com.example.Nov.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class StudentService {


    private final StudentRepository studentRepository;
    private final DepartmentRepository departmentRepository;

    //Getting
    public StudentService(StudentRepository studentRepository, DepartmentRepository departmentRepository){
        this.studentRepository= studentRepository;
        this.departmentRepository = departmentRepository;
    }

    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }

    public Student getStudent(Long id){
        return studentRepository.findById(id).get();
    }

    public Department getDepartmentByStudent(Long id){
        return studentRepository.findById(id).get().getDepartment();
    }

    //post

    public void addStudent(StudentDto studentDto){
        Student student = new Student();
        student.setStdname(studentDto.name);
        Department department = departmentRepository.findById(studentDto.departmentid).get();
        student.setDepartment(department);
        studentRepository.save(student);
    }

    public void addDepartment(String deptname){
        Department department = new Department();
        department.setDepname(deptname);
        departmentRepository.save(department);
    }

}


