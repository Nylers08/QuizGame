package nylers.quizgame.core.managers;

import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.quiz.QuizFileScanner;
import nylers.quizgame.core.quiz.loader.QuizLoader;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class QuizManager {

    private static QuizManager inst;
    private final Map<String, Quiz> quizMap = new HashMap<>();
    private final QuizLoader quizLoader = QuizLoader.getInst();

    public static QuizManager getInst(){
        if(inst == null){
            inst = new QuizManager();
        }
        return inst;
    }


    public void loadAllQuiz(){
        ArrayList<String> ids = QuizFileScanner.getInst().getCopyQuizIds();
        for (String id : ids){
            getOrLoadQuiz(id);
        }
    }

    public void addQuiz(Quiz quiz){
        quizMap.put(quiz.getId(), quiz);
    }

    public boolean existQuiz(String quizId){
        return quizMap.containsKey(quizId);
    }

    public Quiz getQuiz(String quizId){
        return quizMap.get(quizId);
    }

    public Quiz getOrLoadQuiz(String quizId){
        if(!quizMap.containsKey(quizId)){
            Quiz quiz = quizLoader.loadQuiz(quizId);
            addQuiz(quiz);
        }
        return quizMap.get(quizId);
    }
}
