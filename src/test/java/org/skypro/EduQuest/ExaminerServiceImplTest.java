package org.skypro.EduQuest;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.skypro.EduQuest.model.Question;
import org.skypro.EduQuest.servise.ExaminerServiceImpl;
import org.skypro.EduQuest.servise.QuestionService;
import org.springframework.web.server.ResponseStatusException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
public class ExaminerServiceImplTest {
    private ExaminerServiceImpl examinerService;
    private QuestionService questionService;
    @BeforeEach
    void setUp() {
        questionService = Mockito.mock(QuestionService.class);
        examinerService = new ExaminerServiceImpl(questionService);
    }
    @Test
    void testGetQuestionsWithValidAmount() {
        Question question1 = new Question("Вопрос 1", "Ответ 1");
        Question question2 = new Question("Вопрос 2", "Ответ 2");
        Set<Question> questionSet = new HashSet<>(Arrays.asList(question1, question2));

        when(questionService.findAllQuestions()).thenReturn(questionSet);

        Set<Question> questions = examinerService.getQuestions(1);
        assertEquals(1, questions.size());
        assertTrue(questions.contains(question1) || questions.contains(question2));
    }
    @Test
    void testGetQuestionsWithExceedingAmount() {
        Question question1 = new Question("Вопрос 1", "Ответ 1");
        Question question2 = new Question("Вопрос 2", "Ответ 2");
        Set<Question> questionSet = new HashSet<>(Arrays.asList(question1, question2));

        when(questionService.findAllQuestions()).thenReturn(questionSet);

        Exception exception = assertThrows(ResponseStatusException.class, () -> {
            examinerService.getQuestions(3);
        });
        assertEquals("404 NOT_FOUND \"Запрашиваемое количество вопросов превышает доступное количество.\"", exception.getMessage());
    }
}
