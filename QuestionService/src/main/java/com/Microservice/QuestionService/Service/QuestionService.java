package com.Microservice.QuestionService.Service;


import com.Microservice.QuestionService.DAO.QuestionDao;
import com.Microservice.QuestionService.Modals.Question;
import com.Microservice.QuestionService.Modals.Response;
import com.Microservice.QuestionService.Modals.questionWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {

    @Autowired
    QuestionDao questionDao;

    public ResponseEntity<List<Question>> getAllQuestions() {
        try {
            return new ResponseEntity<>(questionDao.findAll(), HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
    }

    public List<Question> getQuestionByCategory(String category) {
        return questionDao.findByCategory(category);
    }

    public void addQuestion(Question question) {
        questionDao.save(question);
    }

    public ResponseEntity<List<Integer>> generateQuestions(String category, int numQ) {
        List<Integer> questions = questionDao.findRandom(category, numQ);
        return new ResponseEntity<>(questions,HttpStatus.OK);
    }

    public ResponseEntity<List<questionWrapper>> getQuestionById(List<Integer> quesIDs) {
        List<Question> questions = new ArrayList<>();
        List<questionWrapper> wrappers=new ArrayList<>();

        for (Integer quesID : quesIDs) {
            questions.add(questionDao.findById(quesID).get());
        }

        for(Question question : questions){
            questionWrapper qw=new questionWrapper(question.getSerial_number(),
                    question.getQuestion(),
                    question.getOption_a(),
                    question.getOption_b(),
                    question.getOption_c(),
                    question.getOption_d());
            wrappers.add(qw);
        }
    return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScoreForQuiz(List<Response> resp){
       int score=0;

       for(Response r : resp){
           Question q=questionDao.findById(r.getId()).get();
           if(r.getResponse().equals(q.getCorrect_answer()))
               score++;
       }
       return new ResponseEntity<>(score,HttpStatus.OK);
    }
}


