package nylers.quizgame.core.sceneObjects.editQuestBtn;

import javafx.scene.layout.AnchorPane;
import lombok.Getter;
import nylers.quizgame.core.quiz.Quest;

public class EditQuestPane extends AnchorPane {

    @Getter private Quest quest;

    @Getter private SelectEditQuestBtn selectQuestBtn;

    public EditQuestPane(Quest quest, double x, double y){
        this.quest = quest;

        setLayoutX(x);
        setLayoutY(y);

        setBtnToPane();
    }

    private void setBtnToPane(){
        initBtns();

        getChildren().clear();
        getChildren().addAll(selectQuestBtn);
    }

    private void initBtns(){
        this.selectQuestBtn = new SelectEditQuestBtn(quest);
    }


}
