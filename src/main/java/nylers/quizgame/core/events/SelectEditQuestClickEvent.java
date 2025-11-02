package nylers.quizgame.core.events;

import javafx.event.Event;
import javafx.event.EventType;
import lombok.Getter;
import nylers.quizgame.core.sceneObjects.editQuestBtn.AbstractEditQuestBtn;
import nylers.quizgame.core.sceneObjects.editQuestBtn.ChangeQuestBackgroundBtn;
import nylers.quizgame.core.sceneObjects.editQuestBtn.SelectEditQuestBtn;

public class SelectEditQuestClickEvent extends Event {
    public static final EventType<SelectEditQuestClickEvent> SELECT_QUEST_CLICK = new EventType<>(Event.ANY, "SELECT_EDIT_QUEST_BTN_CLICKED");

    @Getter
    private final AbstractEditQuestBtn sourceButton;

    public SelectEditQuestClickEvent(AbstractEditQuestBtn sourceButton){
        super(SELECT_QUEST_CLICK);
        this.sourceButton = sourceButton;
    }
}
