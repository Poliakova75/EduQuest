package org.skypro.EduQuest.servise;
import org.skypro.EduQuest.model.Question;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private Set<Question> questions = new HashSet<>();
    private final Random random = new Random();
    @Override
    public void addQuestion(Question question) {
        questions.add(question);
    }
    public Question add(String question, String answer) {
        Question newQuestion = new Question(question, answer);
        questions.add(newQuestion);
        return newQuestion;
    }
    @Override
    public void removeQuestion(Question question) {
        questions.remove(question);
    }
    public Question remove(Question question) {
        if (questions.remove(question)) {
            return question;
        }
        return null;
    }

    @Override
    public Set<Question> findAllQuestions() {
        return questions;
    }
    public Collection<Question> getAll() {
        return questions;
    }
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            return null;
        }
        int index = random.nextInt(questions.size());
        return questions.toArray(new Question[0])[index];
    }
}