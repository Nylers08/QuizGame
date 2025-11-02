package nylers.quizgame.core.events;

import javafx.event.Event;
import javafx.event.EventType;
import lombok.Getter;
import nylers.quizgame.core.sceneObjects.AnswerBtn;

public class AnswerBtnClickEvent extends Event {

    public static final EventType<AnswerBtnClickEvent> ANSWER_CLICKED = new EventType<>(Event.ANY, "ANSWER_BTN_CLICKED");

    @Getter
    private final AnswerBtn sourceButton;

    public AnswerBtnClickEvent(AnswerBtn sourceButton){
        super(ANSWER_CLICKED);
        this.sourceButton = sourceButton;
    }
}
