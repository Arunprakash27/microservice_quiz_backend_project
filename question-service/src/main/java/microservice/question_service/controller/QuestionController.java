package microservice.question_service.controller;

import microservice.question_service.dto.QuestionReq;
import microservice.question_service.dto.Response;
import microservice.question_service.entity.Question;
import microservice.question_service.service.QuestionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/questions")
public class QuestionController {

    private final QuestionService questionService;

    public QuestionController(QuestionService questionService) {
        this.questionService = questionService;
    }

    @GetMapping
    public ResponseEntity<List<QuestionReq>> getAllQuestions(){
        List<QuestionReq> allQuestions = questionService.getAllQuestions();
        return ResponseEntity.ok(allQuestions);
    }

    @GetMapping("/{category}")
    public ResponseEntity<List<QuestionReq>> getQuestionsByCategory(@PathVariable String category){
        List<QuestionReq> questionsByCategory=questionService.getQuestionsByCategory(category);
        return ResponseEntity.ok(questionsByCategory);
    }

    @PostMapping
    public ResponseEntity<String> addQuestion(@RequestBody Question question){
        QuestionReq question1 = questionService.addQuestion(question);
        return (question1!=null)? ResponseEntity.ok("CREATED"):new ResponseEntity<>("CANT ADD",HttpStatus.NOT_FOUND);
    }

    @GetMapping("/getQuestionIds")
    public ResponseEntity<List<Integer>> getQuestionIdForQuiz(@RequestParam String categoryName, @RequestParam int numQuestion){
        System.out.println("Category Name & number of Questions "+categoryName+" "+ numQuestion);
        return ResponseEntity.ok(questionService.getQuestionIdsForQuiz(categoryName,numQuestion));
    }

    @PostMapping("/getQuestions")
    public ResponseEntity<List<QuestionReq>> getQuestionsFromId(@RequestBody List<Integer> questionIds){
        return ResponseEntity.ok(questionService.getQuestionsForQuiz(questionIds));
    }

    @PostMapping("/score")
    public ResponseEntity<Integer> calculateScore(@RequestBody List<Response>responses){
        return ResponseEntity.ok(questionService.calcScore(responses));
    }

}