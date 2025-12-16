package com.ryutoa.koumu_mini_app;

import com.ryutoa.koumu_mini_app.model.Student;
import com.ryutoa.koumu_mini_app.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class KoumuMiniAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(KoumuMiniAppApplication.class, args);
    }

    // アプリ起動時に一度だけ実行される「初期データ投入」用の処理
    @Bean
    public CommandLineRunner initData(StudentRepository studentRepository) {
        return args -> {
            if (studentRepository.count() == 0) {
                studentRepository.save(new Student(null, 1, "1A", "山田 太郎", "文系"));
                studentRepository.save(new Student(null, 1, "1A", "佐藤 花子", "理系"));
                studentRepository.save(new Student(null, 2, "2B", "鈴木 一郎", "文系"));
            }
        };
    }
}
