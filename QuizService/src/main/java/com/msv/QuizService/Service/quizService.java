package com.msv.QuizService.Service;


import com.msv.QuizService.DAO.quizDao;
import com.msv.QuizService.Modals.Quiz;
import com.msv.QuizService.Modals.Response;
import com.msv.QuizService.Modals.questionWrapper;
import com.msv.QuizService.feign.quizInterface;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class quizService {

    @Autowired
    quizDao QuizDao;

    @Autowired
    quizInterface quizinterface;


    public ResponseEntity<String> createQuiz(String name, String category, int numQ) {
        List<Integer> questions=quizinterface.generateQuestionsForQuiz(category, numQ).getBody();
        Quiz quiz=new Quiz();
        quiz.setName(name);
        System.out.println(name);
        quiz.setQuestionId(questions);
        QuizDao.save(quiz);

        return new ResponseEntity<>("Success", HttpStatus.CREATED);
    }

    public ResponseEntity<List<questionWrapper>> getQuizQuestions(Integer id) {
         Quiz quiz=QuizDao.findById(id).get();

         List<Integer> questionIdForUser=quiz.getQuestionId();
         ResponseEntity<List<questionWrapper>> questionForUser=quizinterface.getQuestionsforQuiz(questionIdForUser);
        return questionForUser;
    }

    //
    public ResponseEntity<Integer> getScore(int id, List<Response> resp){
         ResponseEntity<Integer> score=quizinterface.getScore(resp);
         return score;
    }
}
