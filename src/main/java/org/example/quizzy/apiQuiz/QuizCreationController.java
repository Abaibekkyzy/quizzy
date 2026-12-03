package org.example.quizzy.apiQuiz;

import lombok.RequiredArgsConstructor;
import org.example.quizzy.model.AnswerOption;
import org.example.quizzy.model.Question;
import org.example.quizzy.model.Quiz;
import org.example.quizzy.service.AnswerOptionService;
import org.example.quizzy.service.QuestionService;
import org.example.quizzy.service.QuizService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;

@Controller
@RequiredArgsConstructor
public class QuizCreationController { //HTML формасы арқылы Quiz құру және базаға сақтау.

        private final QuizService quizService;
        private final QuestionService questionService;
        private final AnswerOptionService answerOptionService;

        // Quiz creation page
        @GetMapping("/add-quiz")
        public String addQuizPage() {
            return "addQuizPage";
        }

        // Form data қабылдайтын method
        @PostMapping("/to-add-quiz")
        public String toAddQuiz(@RequestParam Map<String, String> params) {

            // 1. Quiz мәліметтерін аламыз
            Quiz quiz = new Quiz();

            quiz.setTitle(params.get("quiz_title"));
            quiz.setDescription(params.get("quiz_description"));

            // 2. Quiz-ді базаға сақтаймыз
            Quiz savedQuiz = quizService.addQuiz(quiz);

            // Question index
            int questionNumber = 0;

            // 3. Question-дар бар болғанша цикл жұмыс істейді
            while (params.containsKey("question_text_" + questionNumber)) {

                // Question мәтінін аламыз
                String questionText =
                        params.get("question_text_" + questionNumber);

                // 4. Question объектісін құрамыз
                Question question = new Question();

                question.setText(questionText);
                question.setPoints(1);
                question.setQuiz(savedQuiz);

                // 5. Question-ды базаға сақтаймыз
                Question savedQuestion =
                        questionService.addQuestion(question);

                // 6. Answer-лерді аламыз
                String[] answers = {
                        params.get("answer1_" + questionNumber),
                        params.get("answer2_" + questionNumber),
                        params.get("answer3_" + questionNumber),
                        params.get("answer4_" + questionNumber)
                };

                // 7. Дұрыс жауаптың нөмірін аламыз
                int correctAnswer = Integer.parseInt(
                        params.get("correct_answer_" + questionNumber)
                );

                // 8. Төрт AnswerOption сақтаймыз
                for (int i = 0; i < answers.length; i++) {

                    AnswerOption answerOption = new AnswerOption();

                    answerOption.setText(answers[i]);
                    answerOption.setQuestion(savedQuestion);

                    // Дұрыс жауапты анықтаймыз
                    answerOption.setCorrect(i + 1 == correctAnswer);

                    // AnswerOption-ды базаға сақтаймыз
                    answerOptionService.addAnswerOption(answerOption);
                }

                // Келесі Question-ға өтеміз
                questionNumber++;
            }

            // 9. Quiz сақталғаннан кейін бағыттаймыз
            return "redirect:/play/quiz/" + savedQuiz.getId();
        }
}
