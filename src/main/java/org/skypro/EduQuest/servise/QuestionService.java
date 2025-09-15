package org.skypro.EduQuest.servise;

import org.skypro.EduQuest.model.Question;

import java.util.List;

public interface QuestionService {
    void addQuestion(Question question);
    void removeQuestion(Question question);
    List<Question> findAllQuestions();

    Question getRandomQuestion();
}
