package com.Microservice.QuestionService.Controller;

import com.Microservice.QuestionService.Modals.Question;
import com.Microservice.QuestionService.Modals.Response;
import com.Microservice.QuestionService.Modals.questionWrapper;
import com.Microservice.QuestionService.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/question")
public class QuestionController {

    @Autowired
    QuestionService questionService;

    @GetMapping("/getQuestions")
    public ResponseEntity<List<Question>> getQuestions(){
        System.out.println("Getting questions");
        return questionService.getAllQuestions();
    }

    @GetMapping("/getQuestion/{category}")
    public List<Question> getQuestionByCategory(@PathVariable String category){
        System.out.println("Getting questions by category");
        return questionService.getQuestionByCategory(category);
    }

    @PostMapping("addQuestion")
    public String addQuestion(@RequestBody Question question){
        questionService.addQuestion(question);
        return "Success";
    }

    @GetMapping("generate")
    public ResponseEntity<List<Integer>> generateQuestionsForQuiz
            (@RequestParam String category,@RequestParam int numQ) {
        try {
            return questionService.generateQuestions(category, numQ);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("getQuestionsByID")
    public ResponseEntity<List<questionWrapper>> getQuestionsforQuiz(@RequestBody List<Integer> quesIDs){
        try{
            return questionService.getQuestionById(quesIDs);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }

    @PostMapping("getScore")
    public ResponseEntity<Integer> getScore(@RequestBody List<Response> responses){
        try{
            return questionService.getScoreForQuiz(responses);
        }
        catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.badRequest().build();
        }
    }
}
