package nylers.quizgame.core.builders.questsSelector;

import javafx.scene.layout.AnchorPane;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.sceneObjects.SelectQuestBtn;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

import java.util.Map;

public class QuestSelectorBuilder {

    private static QuestSelectorBuilder inst;

    public static QuestSelectorBuilder getInst(){
        if(inst == null){
            inst = new QuestSelectorBuilder();
        }
        return inst;
    }


    private QuestSelectorGeometry geometry = new QuestSelectorGeometry();

    public AnchorPane buildPane(Map<Integer, Quest> quests){
        AnchorPane pane = defaultPane(quests.size());
        geometry.resetCurrentPos();

        int i = 1;
        for (Quest quest : quests.values()){
            SelectQuestBtn btn = new SelectQuestBtn(quest, geometry.currentPos, geometry.btnRadius);
            pane.getChildren().add(btn);
            geometry.moveCurrentPos(i);
            i++;
        }

        ButtonSoundsUtil.setDefaultSounds(pane);

        return pane;
    }

    private AnchorPane defaultPane(int countQuests){
        AnchorPane pane = new AnchorPane();
        double height = ((double) countQuests / geometry.btnInWidth)* geometry.realDist;
        pane.setPrefSize(geometry.screenWidth, height);
        pane.setLayoutX(0);
        pane.setLayoutY(0);
        return pane;
    }
}
