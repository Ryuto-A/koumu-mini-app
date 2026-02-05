package com.ryutoa.koumu_mini_app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

// バリデーション追加
import jakarta.validation.constraints.Max;       // ★追加
import jakarta.validation.constraints.Min;       // ★追加
import jakarta.validation.constraints.NotBlank;  // ★追加
import jakarta.validation.constraints.Size;      // ★追加


@Entity
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;            // 主キー

    @Min(value = 1, message = "学年は1〜3の範囲で入力してください")
    @Max(value = 3, message = "学年は1〜3の範囲で入力してください")
    private int grade;          // 学年（1,2,3）

    @NotBlank(message = "クラスを入力してください")
    @Size(max = 20, message = "クラスは20文字以内で入力してください")
    private String classroom;   // クラス（例: "1A"）

    @Min(value = 1, message = "出席番号は1以上の整数で入力してください")
    private int attendanceNumber; // 出席番号

    @NotBlank(message = "氏名を入力してください")
    @Size(max = 50, message = "氏名は50文字以内で入力してください")
    private String name;        // 氏名

    @NotBlank(message = "コースを入力してください")
    @Size(max = 50, message = "コースは50文字以内で入力してください")
    private String course;      // コース名（例: "文系", "理系"）

    // ★ JPA用のデフォルトコンストラクタ（必須）
    public Student() {
    }

    // ★ 便利コンストラクタ（id なし版：新規作成用）
    public Student(int grade, String classroom, int attendanceNumber, String name, String course) {
        this.grade = grade;
        this.classroom = classroom;
        this.attendanceNumber = attendanceNumber;
        this.name = name;
        this.course = course;
    }

    // ----- getter / setter -----

    public Long getId() {
        return id;
    }

    // id は基本的に自動採番なので setter はあまり使わないが、JPA用に置いておく
    public void setId(Long id) {
        this.id = id;
    }

    public int getGrade() {
        return grade;
    }

    public void setGrade(int grade) {
        this.grade = grade;
    }

    public String getClassroom() {
        return classroom;
    }

    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }

    public int getAttendanceNumber() {
        return attendanceNumber;
    }

    public void setAttendanceNumber(int attendanceNumber) {
        this.attendanceNumber = attendanceNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
