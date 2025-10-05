package com.msv.QuizService.feign;

import com.msv.QuizService.Modals.Question;
import com.msv.QuizService.Modals.Response;
import com.msv.QuizService.Modals.questionWrapper;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QuestionService")
public interface quizInterface {

    @GetMapping("question/generate")
    public ResponseEntity<List<Integer>> generateQuestionsForQuiz
            (@RequestParam String category, @RequestParam Integer numQ);

    @PostMapping("question/getQuestionsByID")
    public ResponseEntity<List<questionWrapper>> getQuestionsforQuiz(@RequestBody List<Integer> quesIDs);

    @PostMapping("question/getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses);
}
