package com.ryutoa.koumu_mini_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller  // このクラスは「画面への入り口（Controller）」ですよ、という宣言
public class HomeController {

    @GetMapping("/")  // HTTP GET / にマッピング
    public String index(Model model) {
        // 画面に渡すデータを詰める（とりあえず文字列1つだけ）
        model.addAttribute("message", "校務ミニアプリ（仮）へようこそ");

        // templates/index.html を表示する、という意味
        return "index";
    }
}
