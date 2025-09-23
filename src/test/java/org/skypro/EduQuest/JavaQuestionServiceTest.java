package org.skypro.EduQuest;
import org.junit.jupiter.api.Test;
import org.skypro.EduQuest.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.skypro.EduQuest.servise.JavaQuestionService;

import java.util.Iterator;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class JavaQuestionServiceTest {
    private JavaQuestionService questionService;
    @BeforeEach
    void setUp() {
        questionService = new JavaQuestionService();
    }
    @Test
    void testAddAndFindQuestion() {
        Question question = new Question("Какой тип данных используется для хранения целых чисел?", "int");
        questionService.addQuestion(question);
        Set<Question> questions = questionService.findAllQuestions();
        assertEquals(1, questions.size());
        Iterator<Question> iterator = questions.iterator();
        assertTrue(iterator.hasNext());
        Question retrievedQuestion = iterator.next();
        assertEquals("Какой тип данных используется для хранения целых чисел?", retrievedQuestion.getQuestion());
    }
    @Test
    void testRemoveQuestion() {
        Question question = new Question("Какой тип данных используется для хранения целых чисел?", "int");
        questionService.addQuestion(question);
        questionService.removeQuestion(question);
        Set<Question> questions = questionService.findAllQuestions();
        assertEquals(0, questions.size());
    }
}
