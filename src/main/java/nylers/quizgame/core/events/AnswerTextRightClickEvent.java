package nylers.quizgame.core.events;

import javafx.event.Event;
import javafx.event.EventType;
import lombok.Getter;
import nylers.quizgame.core.sceneObjects.answerTextArea.AnswerTextArea;

public class AnswerTextRightClickEvent extends Event {

    public static final EventType<AnswerTextRightClickEvent> ANSWER_TEXT_RIGHT_CLICKED = new EventType<>(Event.ANY, "ANSWER_TEXT_RIGHT_CLICKED");

    @Getter
    private final AnswerTextArea sourceArea;

    public AnswerTextRightClickEvent(AnswerTextArea sourceArea){
        super(ANSWER_TEXT_RIGHT_CLICKED);
        this.sourceArea = sourceArea;
    }
}
