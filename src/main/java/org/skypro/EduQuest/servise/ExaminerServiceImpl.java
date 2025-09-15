package org.skypro.EduQuest.servise;

import org.skypro.EduQuest.model.Question;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class ExaminerServiceImpl implements ExaminerService {
    private final QuestionService questionService;

    @Autowired
    public ExaminerServiceImpl(QuestionService questionService) {
        this.questionService = questionService;
        generateRandomQuestions();
    }

    private void generateRandomQuestions() {
        HashSet<Question> uniqueQuestions = new HashSet<>();
        while (uniqueQuestions.size() < 10) {
            Question randomQuestion = questionService.getRandomQuestion();
            if (randomQuestion != null) {
                uniqueQuestions.add(randomQuestion);
            }
        }
        uniqueQuestions.forEach(questionService::addQuestion);
    }
    @Override
    public List<Question> getQuestions(int amount) {
        List<Question> allQuestions = questionService.findAllQuestions();
        if (amount > allQuestions.size()) { throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Запрашиваемое количество вопросов превышает доступное количество.");
        }
        List<Question> selectedQuestions = new ArrayList<>();
        for (int i = 0; i < amount; i++) {
            Question question = questionService.getRandomQuestion();
            if (question != null) {
                selectedQuestions.add(question);
            }
        }
        return selectedQuestions;
    }
}
