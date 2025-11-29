package microservice.quiz_service.feign;

import microservice.quiz_service.dto.QuestionReq;
import microservice.quiz_service.dto.Response;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuizFeignInterface {

    @GetMapping("/questions/getQuestionIds")
    ResponseEntity<List<Integer>> getQuestionIdForQuiz(@RequestParam String categoryName, @RequestParam int numQuestion);

    @PostMapping("/questions/getQuestions")
    ResponseEntity<List<QuestionReq>> getQuestionsFromId(@RequestBody List<Integer> questionIds);

    @PostMapping("/questions/score")
    ResponseEntity<Integer> calculateScore(@RequestBody List<Response>responses);

}
