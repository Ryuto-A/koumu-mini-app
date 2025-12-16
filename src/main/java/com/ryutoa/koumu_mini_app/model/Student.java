package com.ryutoa.koumu_mini_app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity                     // このクラスはDBテーブルと対応する「エンティティ」ですよ
@Table(name = "students")   // 対応するテーブル名（students）
public class Student {

    @Id                                          // 主キー（Primary Key）
    @GeneratedValue(strategy = GenerationType.IDENTITY) // 自動採番
    private Long id;

    private int grade;        // 学年
    private String classroom; // クラス
    private String name;      // 氏名
    private String course;    // コース

    protected Student() {
        // JPA（フレームワーク）が使うためのデフォルトコンストラクタ
    }

    public Student(Long id, int grade, String classroom, String name, String course) {
        this.id = id;
        this.grade = grade;
        this.classroom = classroom;
        this.name = name;
        this.course = course;
    }

    // --- getter / setter ---

    public Long getId() {
        return id;
    }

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
