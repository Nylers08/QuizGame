package nylers.quizgame.core.quiz.saver;

import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.quiz.Quiz;

import java.util.HashMap;
import java.util.Map;

public class QuizSaveBuilder {

    public static Map<String, Object> buildSaveData(Quiz quiz){
        Map<String, Object> data = new HashMap<>();
        data.put("meta", buildMetaSection(quiz));
        data.put("questions", buildQuestionsSection(quiz));
        return data;
    }

    private static Map<String, Object> buildMetaSection(Quiz quiz){
        Map<String, Object> metaSection = new HashMap<>();
        metaSection.put("name", quiz.getName());
        metaSection.put("description", quiz.getDesc());
        metaSection.put("background-name", quiz.getBackground().getName());
        return metaSection;
    }

    private static Map<String, Object> buildQuestionsSection(Quiz quiz){
        Map<String, Object> questionsSection = new HashMap<>();

        for (Quest quest : quiz.getQuestions().values()){
            String key = String.valueOf(quest.getNumber());
            Map<String, Object> questSection = buildQuestSection(quest);

            questionsSection.put(key, questSection);
        }

        return questionsSection;
    }

    private static Map<String, Object> buildQuestSection(Quest quest){
        Map<String, Object> questSection = new HashMap<>();

        questSection.put("background-name", quest.getBackground().getName());
        questSection.put("text", quest.getText());
        questSection.put("correct", quest.getCorrectNumAnswer());

        for (Map.Entry<Integer, String> entry : quest.getAnswers().entrySet()){
            String key = String.valueOf(entry.getKey());
            questSection.put(key, entry.getValue());
        }

        return questSection;
    }


}
