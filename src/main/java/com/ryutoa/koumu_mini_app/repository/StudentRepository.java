package com.ryutoa.koumu_mini_app.repository;

import com.ryutoa.koumu_mini_app.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
    // ここに「学年で絞り込み」など、カスタムメソッドも後で増やせる
}
