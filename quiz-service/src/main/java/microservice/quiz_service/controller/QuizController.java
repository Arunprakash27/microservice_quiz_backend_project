package microservice.quiz_service.controller;

import microservice.quiz_service.dto.QuestionReq;
import microservice.quiz_service.dto.QuizReq;
import microservice.quiz_service.dto.Response;
import microservice.quiz_service.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    @PostMapping
    public ResponseEntity<String> createQuiz(@RequestBody QuizReq quizReq){
        return (quizService.createQuiz(quizReq)!=null)? ResponseEntity.ok("CREATED"):new ResponseEntity<>("FAILED", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @GetMapping("/{quizId}")
    public ResponseEntity<List<QuestionReq>> getQuestionsForQuiz(@PathVariable Integer quizId){
        return ResponseEntity.ok(quizService.getQuestionsFromIds(quizId));
    }

    @PostMapping("/score")
    public ResponseEntity<Integer> calcScore(@RequestBody List<Response> responses){
        return ResponseEntity.ok(quizService.calculateScore(responses));
    }

}
