package org.skypro.EduQuest.servise;
import org.skypro.EduQuest.model.Question;
import java.util.Set;
public interface QuestionService {
    void addQuestion(Question question);
    void removeQuestion(Question question);
    Set<Question> findAllQuestions();
    Question getRandomQuestion();
}
