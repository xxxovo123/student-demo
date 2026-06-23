package com.example.test1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @GetMapping
    public List<Student> getAll() {
        return studentRepository.findAll();
    }

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        if (student.getAge() == null) {
            student.setAge(18);
        }
        String phone = student.getPhone();
        if (phone == null || !phone.matches("\\d{11}")) {
            return "错误：手机号必须是11位数字！";
        }
        if (student.getStudentNo() == null || student.getStudentNo().isEmpty()) {
            return "错误：学号不能为空！";
        }
        Student existing = studentRepository.findByStudentNo(student.getStudentNo());
        if (existing != null) {
            return "错误：学号 " + student.getStudentNo() + " 已存在！";
        }
        studentRepository.save(student);
        return "学生保存成功！学号：" + student.getStudentNo();
    }
}
