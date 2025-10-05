package com.msv.QuizService.DAO;


import com.msv.QuizService.Modals.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;

public interface quizDao extends JpaRepository<Quiz, Integer> {
}
