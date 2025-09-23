package org.skypro.EduQuest.servise;
import org.skypro.EduQuest.model.Question;

import java.util.Set;

public interface ExaminerService {
    Set<Question> getQuestions(int amount);
}
