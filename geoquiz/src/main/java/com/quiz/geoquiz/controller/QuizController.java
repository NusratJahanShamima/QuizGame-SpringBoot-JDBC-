package com.quiz.geoquiz.controller;

import com.quiz.geoquiz.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class QuizController {

    @Autowired
    private StudentRepository repository;

    private String loggedStudentId;

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String studentId, Model model) {
        if (repository.isValidStudent(studentId)) {
            loggedStudentId = studentId;
            return "quiz";
        } else {
            model.addAttribute("error", "অবৈধ ছাত্র আইডি!");
            return "login";
        }
    }

    @PostMapping("/submitQuiz")
    public String submitQuiz(@RequestParam String q1,
                             @RequestParam String q2,
                             Model model) {
        int score = 0;
        if (q1.equals("b")) score += 17;
        if (q2.equals("a")) score += 17;


        repository.saveResult(loggedStudentId, score);

        model.addAttribute("score", score);
        return "result";
    }
}
