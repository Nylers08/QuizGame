package nylers.quizgame.core.sceneObjects.editQuestBtn;

import javafx.event.Event;
import javafx.scene.control.Button;
import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.quiz.Quest;

public abstract class AbstractEditQuestBtn extends Button{

    @Getter protected final Quest quest;
    @Getter @Setter protected Event event;

    public AbstractEditQuestBtn(Quest quest, double width, double height, double x, double y){
        this.quest = quest;

        setPrefWidth(width);
        setPrefHeight(height);
        setLayoutX(x);
        setLayoutY(y);

        setOnAction(e->click());
    }

    public AbstractEditQuestBtn(Quest quest, Button button){
        this(
                quest,
                button.getPrefWidth(),
                button.getPrefHeight(),
                button.getLayoutX(),
                button.getLayoutY()
        );
    }

    protected void click(){
        fireEvent(event);
    }
}
