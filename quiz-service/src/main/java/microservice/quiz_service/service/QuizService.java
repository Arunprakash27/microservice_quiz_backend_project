package microservice.quiz_service.service;

import microservice.quiz_service.dto.QuestionReq;
import microservice.quiz_service.dto.QuizReq;
import microservice.quiz_service.dto.Response;
import microservice.quiz_service.entity.Quiz;
import microservice.quiz_service.feign.QuizFeignInterface;
import microservice.quiz_service.repo.QuizRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Service
public class QuizService {

    private final QuizFeignInterface feignInterface;
    private final QuizRepo quizRepo;

    public QuizService(QuizFeignInterface feignInterface, QuizRepo quizRepo) {
        this.feignInterface = feignInterface;
        this.quizRepo = quizRepo;
    }

    public Quiz createQuiz(QuizReq quizReq) {

        List<Integer> questionIds=feignInterface.getQuestionIdForQuiz(quizReq.getCategoryName(),quizReq.getNumQuestions()).getBody();
        Quiz quiz=new Quiz(quizReq.getTitle(),questionIds);
        return quizRepo.save(quiz);
    }

    public List<QuestionReq> getQuestionsFromIds(int quizId){
        Optional<Quiz> quiz = quizRepo.findById(quizId);
        if(quiz.isPresent()){
            List<Integer> questionIds = quiz.get().getQuestionIds();
            return feignInterface.getQuestionsFromId(questionIds).getBody();
        }
        return new ArrayList<>();
    }

    public int calculateScore(List<Response>responses){
        Integer body = feignInterface.calculateScore(responses).getBody();
        return (body!=null)? body:0;
    }
}
