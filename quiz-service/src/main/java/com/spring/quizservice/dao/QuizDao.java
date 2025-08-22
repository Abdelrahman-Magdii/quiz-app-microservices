package com.spring.quizservice.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.spring.quizservice.model.Quiz;

@Repository
public interface QuizDao extends JpaRepository<Quiz,Integer> {
}
