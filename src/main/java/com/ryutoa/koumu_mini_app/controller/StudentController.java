package com.ryutoa.koumu_mini_app.controller;

import com.ryutoa.koumu_mini_app.model.Student;
import com.ryutoa.koumu_mini_app.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    // コンストラクタインジェクション：Spring が自動で Repository を注入してくれる
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public String index(Model model) {
        // ★ 仮データではなく、DBからすべての生徒を取得
        List<Student> students = studentRepository.findAll();

        model.addAttribute("students", students);
        return "students/index";
    }
}
