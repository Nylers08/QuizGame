package nylers.quizgame.core.sceneObjects.editQuestBtn;

import javafx.event.Event;
import javafx.scene.control.Button;
import lombok.Getter;
import nylers.quizgame.core.events.ChangeBackgroundClickEvent;
import nylers.quizgame.core.quiz.Quest;

public class ChangeQuestBackgroundBtn extends AbstractEditQuestBtn {

    public ChangeQuestBackgroundBtn(Quest quest, double width, double height, double x, double y) {
        super(quest, width, height, x, y);
        setEvent(new ChangeBackgroundClickEvent(this));

        setText();
    }

    public ChangeQuestBackgroundBtn(Quest quest){
        this(quest, 80, 80, 310, 0);
    }

    public ChangeQuestBackgroundBtn(Quest quest, Button button) {
        this(quest, button.getPrefWidth(), button.getHeight(), button.getLayoutX(), button.getLayoutY());
    }

    private void setText(){
        setText("Фон");
    }
}
