package nylers.quizgame.core.quiz;

import lombok.Getter;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DefaultQuestAnswers {

    private static final Map<Integer, String> defaultQuestAnswers;

    static {
        defaultQuestAnswers = new HashMap<>();
        defaultQuestAnswers.put(1, "Ответ 1");
        defaultQuestAnswers.put(2, "Ответ 2");
        defaultQuestAnswers.put(3, "Ответ 3");
        defaultQuestAnswers.put(4, "Ответ 4");
    }

    public static Map<Integer, String> getDefaultQuestAnswers(){
        return new HashMap<>(defaultQuestAnswers);
    }
}
