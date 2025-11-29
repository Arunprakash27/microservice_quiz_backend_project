package microservice.question_service.service;

import microservice.question_service.dto.QuestionReq;
import microservice.question_service.dto.Response;
import microservice.question_service.entity.Question;
import microservice.question_service.repo.QuestionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class QuestionService {

    private final QuestionRepository questionRepository;

    public QuestionService(QuestionRepository questionRepository) {
        this.questionRepository = questionRepository;
    }

    public List<QuestionReq> getAllQuestions() {
        List<Question> allQuestions=questionRepository.findAll();
        return allQuestions.stream().map(Question::entityToDto).toList();
    }

    public List<QuestionReq> getQuestionsByCategory(String category) {
        List<Question>allQuesByCat= questionRepository.findByCategory(category);
        return allQuesByCat.stream().map(Question::entityToDto).toList();
    }

    public QuestionReq addQuestion(Question question) {
        return questionRepository.save(question).entityToDto();
    }

    public List<Integer> getQuestionIdsForQuiz(String category, int numberOfQuestion){
        return questionRepository.findRandomQuestionsByCategory(category, numberOfQuestion);
    }

    public List<QuestionReq> getQuestionsForQuiz(List<Integer> questionIds){
        return questionIds.stream().map(questionRepository::findById).flatMap(Optional::stream).map(Question::entityToDto).toList();
    }

    public int calcScore(List<Response> responses){
        int right=0;
        for(Response response:responses){

            Optional<Question> questionById = questionRepository.findById(response.getQuestionId());
            if(questionById.isPresent()){
            if(response.getResponse().equals(questionById.get().getRightAnswer())) right++;
            }
        }
        return right;
    }

}