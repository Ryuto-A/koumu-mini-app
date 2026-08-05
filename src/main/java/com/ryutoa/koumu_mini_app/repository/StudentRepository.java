package com.ryutoa.koumu_mini_app.repository;

import com.ryutoa.koumu_mini_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List; // リスト機能を追加

public interface StudentRepository extends JpaRepository<Student, Long> {
    // ここに「学年で絞り込み」など、カスタムメソッドも後で増やせる↓.
    // 学年とクラスで検索
    List<Student> findByGradeAndClassroom(Integer grade, String classroom);

    // 学年だけで検索（クラス未指定の場合）
    List<Student> findByGrade(Integer grade);

    // クラス単独で検索（学年未指定の場合）
    List<Student> findByClassroom(String classroom);
}
