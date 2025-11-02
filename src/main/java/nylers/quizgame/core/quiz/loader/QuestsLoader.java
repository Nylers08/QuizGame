package nylers.quizgame.core.quiz.loader;

import javafx.scene.image.Image;
import nylers.quizgame.core.managers.imageManger.ImageLoader;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.utils.ManageUtils;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class QuestsLoader {

    private static QuestsLoader inst;
    private final QuizDataProvider loadManager = QuizDataProvider.getInst();

    public static QuestsLoader getInst(){
        if(inst == null){
            inst = new QuestsLoader();
        }
        return inst;
    }


    public Map<Integer, Quest> loadQuests(String quizId){
        Map<Integer, Map<String, Object>> questsData = fetchQuestsData(quizId);
        return parseDataToQuestMap(questsData);
    }

    private Map<Integer, Map<String, Object>> fetchQuestsData(String quizId){
        Map<String, Object> quizData = loadManager.getQuizData(quizId);
        Map<Object, Object> questsSection = (Map<Object, Object>) quizData.get("questions");
        return parseQuestsSection(questsSection);
    }

    private Map<Integer, Map<String, Object>> parseQuestsSection(Map<Object, Object> section){
        Map<Integer, Map<String, Object>> questsData = new LinkedHashMap<>();
        for (Object key : section.keySet()){
            int id = ManageUtils.objectToInt(key);
            questsData.put(id, (Map<String, Object>) section.get(key));
        }

        return questsData;
    }

    private Map<Integer, Quest> parseDataToQuestMap(Map<Integer, Map<String, Object>> questsData){
        Map<Integer, Quest> quests = new HashMap<>();
        for (Map.Entry<Integer, Map<String, Object>> entry : questsData.entrySet()){
            int numQuest = entry.getKey();
            Quest quest = parseDataToQuest(numQuest, entry.getValue());

            quests.put(numQuest, quest);
        }

        return quests;
    }

    private Quest parseDataToQuest(int numQuest, Map<String, Object> questData){
        String backgroundName = (String) questData.get("background-name");
        NamedImage background = ImageManager.getInst().getImage(backgroundName);

        String text = (String) questData.get("text");
        int correctNumAnswer = (Integer) questData.get("correct");
        Map<Integer, String> answers = parseDataToAnswers(questData);

        return new Quest(numQuest, background, text, correctNumAnswer, answers);
    }

    private Map<Integer, String> parseDataToAnswers(Map<String, Object> questData){
        Map<Integer,String> answers = new HashMap<>();
        for (int i = 1; i < 5; i++){
            String answer = (String) questData.get(String.valueOf(i));

            answers.put(i, answer);
        }

        return answers;
    }
}
