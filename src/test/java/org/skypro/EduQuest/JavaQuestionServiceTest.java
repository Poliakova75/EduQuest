package org.skypro.EduQuest;
import org.junit.jupiter.api.Test;
import org.skypro.EduQuest.model.Question;
import org.junit.jupiter.api.BeforeEach;
import org.skypro.EduQuest.servise.JavaQuestionService;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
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
        List<Question> questions = questionService.findAllQuestions();
        assertEquals(1, questions.size());
        assertEquals("Какой тип данных используется для хранения целых чисел?", questions.get(0).getQuestion());
    }
    @Test
    void testRemoveQuestion() {
        Question question = new Question("Какой тип данных используется для хранения целых чисел?", "int");
        questionService.addQuestion(question);
        questionService.removeQuestion(question);
        List<Question> questions = questionService.findAllQuestions();
        assertEquals(0, questions.size());
    }
}
