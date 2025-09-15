package org.skypro.EduQuest.servise;
import org.skypro.EduQuest.model.Question;
import java.util.List;
public interface ExaminerService {
    List<Question> getQuestions(int amount);
}
