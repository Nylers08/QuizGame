package nylers.quizgame.core.quiz;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

public class DefaultQuestions {

    public static Map<Integer, Quest> getDefaultQuestions(){
        Map<Integer, Quest> defaultQuestions = new HashMap<>();
        defaultQuestions.put(1, new Quest(1));
        return new HashMap<>(defaultQuestions);
    }
}
