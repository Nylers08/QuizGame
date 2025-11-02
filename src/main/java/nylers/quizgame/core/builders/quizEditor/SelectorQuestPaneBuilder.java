package nylers.quizgame.core.builders.quizEditor;

import javafx.scene.layout.AnchorPane;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.sceneObjects.editQuestBtn.EditQuestPane;

import java.util.Map;

public class SelectorQuestPaneBuilder {

    private static double stepDown = 80;
    private static double currentY = 0-stepDown;

    public static AnchorPane build(Quiz quiz){
        resetY();
        AnchorPane pane = new AnchorPane();
        Map<Integer, Quest> quests = quiz.getQuestions();
        for (int i = 1; i <= quests.size(); i++) {
            Quest quest = quests.get(i);
            EditQuestPane editQuestPane = buildEditQuestAndMove(quest);
            pane.getChildren().add(editQuestPane);
        }

        return pane;
    }

    private static void resetY(){
        currentY = 0-stepDown;
    }

    private static EditQuestPane buildEditQuestAndMove(Quest quest){
        return new EditQuestPane(quest, 0, (currentY)+=stepDown);
    }
}
