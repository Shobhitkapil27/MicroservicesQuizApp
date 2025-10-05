package com.msv.QuizService.Controller;


import com.msv.QuizService.Modals.Response;
import com.msv.QuizService.Modals.questionWrapper;
import com.msv.QuizService.Modals.quizDTO;
import com.msv.QuizService.Service.quizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class quizController {

    @Autowired
    quizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody quizDTO quizdto){
        try{
            return quizService.createQuiz(quizdto.getName(),quizdto.getCategory(),quizdto.getNumQ());
        }
        catch (Exception e) {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<questionWrapper>> getQuizQuestions(@PathVariable int id){
        try {
            return quizService.getQuizQuestions(id);
        }
        catch(Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @PostMapping("getScore/{id}")
    public ResponseEntity<Integer> getScore(@PathVariable int id,@RequestBody List<Response> resp){
        try {
            return quizService.getScore(id,resp);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}
