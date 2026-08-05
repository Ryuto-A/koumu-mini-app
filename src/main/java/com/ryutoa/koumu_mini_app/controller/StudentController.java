package com.ryutoa.koumu_mini_app.controller;

import com.ryutoa.koumu_mini_app.model.Student;
import com.ryutoa.koumu_mini_app.repository.StudentRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.http.HttpStatus;                    // ★追加
import org.springframework.web.server.ResponseStatusException; // ★追加

import org.springframework.web.bind.annotation.ModelAttribute; // ★追加
import org.springframework.web.bind.annotation.PostMapping;   // ★追加

import java.util.List;

// バリデーションawareにする.
import jakarta.validation.Valid;
import org.springframework.validation.BindingResult;

// 検索機能追加
import org.springframework.web.bind.annotation.RequestParam;  // コントローラで検索条件の受け取り

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    // コンストラクタインジェクション：Spring が自動で Repository を注入してくれる
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @GetMapping
    public String index(
            @RequestParam(name = "grade", required = false) Integer grade,
            @RequestParam(name = "classroom", required = false) String classroom,
            Model model
    ) {
        List<Student> students;

        if (grade != null && classroom != null && !classroom.isBlank()) {
            // 学年＋クラス両方指定 → 絞り込み
            students = studentRepository.findByGradeAndClassroom(grade, classroom);
        } else if (grade != null) {
            // 学年だけ指定 → 学年で絞り込み
            students = studentRepository.findByGrade(grade);
        
        } else if (classroom != null && !classroom.isBlank()) {
            // クラスだけ絞り込み
            students = studentRepository.findByClassroom(classroom);
        
        } else {
            // 何も指定なし → 全件
            students = studentRepository.findAll();
        }

        // 画面側で「フォームの初期値」に使うため、条件も渡しておく
        model.addAttribute("students", students);
        model.addAttribute("searchGrade", grade);
        model.addAttribute("searchClassroom", classroom);

        return "students/index";
    }

    // ★ 生徒詳細表示用のハンドラメソッドを追加
    @GetMapping("/{id}")
    public String show(@PathVariable Long id, Model model) {
        // id から生徒を1件取得（見つからない場合は 404 エラー）
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // View に渡す
        model.addAttribute("student", student);

        // templates/students/show.html を表示
        return "students/show";
    }

    // ★ 生徒新規登録フォームの表示
    @GetMapping("/new")
    public String newStudentForm(Model model) {
        // 空の Student を渡して、フォームと紐づける
        model.addAttribute("student", new Student());
        return "students/new";
    }

    // ★ 生徒新規登録の保存処理
    @PostMapping
    public String create(@Valid @ModelAttribute Student student,
                         BindingResult bindingResult,
                         Model model) {

        // ★ バリデーションエラーがあれば、フォームに戻す
        if (bindingResult.hasErrors()) {
            // エラー付きの student を持ったまま new.html を再表示
            return "students/new";
        }

        // OKなら保存
        studentRepository.save(student);
        return "redirect:/students";
    }

    // ★ 生徒編集フォームの表示
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        // 既存の生徒を取得（なければ 404）
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // 取得した生徒をフォームのモデルとして渡す
        model.addAttribute("student", student);

        // templates/students/edit.html を表示
        return "students/edit";
    }

    // ★ 生徒情報の更新処理
    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("student") Student form,
                         BindingResult bindingResult,
                         Model model) {

        // ★ 入力チェックでエラーがあれば、編集フォームを再表示
        if (bindingResult.hasErrors()) {
            // form にはユーザーの入力＋エラー情報が入っているので、そのまま edit.html を返す
            return "students/edit";
        }

        // まず既存の生徒をDBから取得
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // フォームの値で上書き
        existing.setGrade(form.getGrade());
        existing.setClassroom(form.getClassroom());
        existing.setAttendanceNumber(form.getAttendanceNumber());
        existing.setName(form.getName());
        existing.setCourse(form.getCourse());

        // 保存
        studentRepository.save(existing);

        // 詳細ページにリダイレクト
        return "redirect:/students/" + id;
    }

    // ★ 生徒削除処理
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id) {
        // まず対象の生徒を取得（存在しなければ 404）
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        // 取得できた生徒を削除
        studentRepository.delete(student);

        // 削除後は生徒一覧にリダイレクト
        return "redirect:/students";
    }

}
