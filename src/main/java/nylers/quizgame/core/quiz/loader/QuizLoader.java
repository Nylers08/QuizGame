package nylers.quizgame.core.quiz.loader;

import javafx.scene.image.Image;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.utils.ManageUtils;

import java.util.Map;

public class QuizLoader {

    private static QuizLoader inst;
    private QuizDataProvider loadManager = QuizDataProvider.getInst();
    private QuestsLoader questsLoader = QuestsLoader.getInst();

    public static QuizLoader getInst(){
        if(inst == null){
            inst = new QuizLoader();
        }
        return inst;
    }


    public Quiz loadQuiz(String quizId){
        Map<String, Object> metaSection = getMetaSection(quizId);

        String name = (String) metaSection.get("name");
        String desc = (String) metaSection.get("description");
        String backgroundName = (String) metaSection.get("background-name");
        NamedImage background = ImageManager.getInst().getImageFromSrc(backgroundName);
        Map<Integer, Quest> quests = questsLoader.loadQuests(quizId);

        return new Quiz(quizId, name, desc, background, quests);
    }

    private Map<String, Object> getMetaSection(String quizId){
        Map<String, Object> quizData = loadManager.getQuizData(quizId);
        return (Map<String, Object>) quizData.get("meta");
    }
}
