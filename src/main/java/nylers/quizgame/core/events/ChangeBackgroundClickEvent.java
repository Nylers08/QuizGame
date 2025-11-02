package nylers.quizgame.core.events;

import javafx.event.Event;
import javafx.event.EventType;
import lombok.Getter;
import nylers.quizgame.core.sceneObjects.editQuestBtn.AbstractEditQuestBtn;
import nylers.quizgame.core.sceneObjects.editQuestBtn.ChangeQuestBackgroundBtn;

public class ChangeBackgroundClickEvent extends Event {

    public static final EventType<ChangeBackgroundClickEvent> CHANGE_BACKGROUND_CLICK = new EventType<>(Event.ANY, "CHANGE_BACKGROUND_BTN_CLICKED");

    @Getter
    private final AbstractEditQuestBtn sourceButton;

    public ChangeBackgroundClickEvent(AbstractEditQuestBtn sourceButton){
        super(CHANGE_BACKGROUND_CLICK);
        this.sourceButton = sourceButton;
    }
}
