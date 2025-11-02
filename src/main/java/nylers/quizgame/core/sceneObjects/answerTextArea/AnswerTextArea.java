package nylers.quizgame.core.sceneObjects.answerTextArea;

import javafx.event.Event;
import javafx.scene.Node;
import javafx.scene.control.TextArea;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import lombok.Getter;
import nylers.quizgame.core.events.AnswerTextRightClickEvent;
import nylers.quizgame.core.utils.ManageUtils;

public class AnswerTextArea extends TextArea {

    @Getter private boolean isCorrect;
    @Getter private int number;

    public AnswerTextArea(int number, String text, boolean isCorrect){
        this.number = number;
        setCorrect(isCorrect);

        setWrapText(true);
        setText(text);

        addEventFilter(ContextMenuEvent.CONTEXT_MENU_REQUESTED, Event::consume);
        addEventFilter(MouseEvent.MOUSE_RELEASED, this::rightClickHandler);

        // Делаем это после skin
        this.skinProperty().addListener((obs, oldV, newV) -> {
            Node content = lookup(".content");
            if(content != null){
                content.setOnMouseReleased(this::rightClickHandler);
            }
        });
    }

    public AnswerTextArea(int number, String text, boolean isCorrect, TextArea textArea){
        this(number, text, isCorrect);
        setParamsByTextArea(textArea);
    }

    public void setParamsByTextArea(TextArea textArea){
        setLayoutX(textArea.getLayoutX());
        setLayoutY(textArea.getLayoutY());
        setPrefWidth(textArea.getPrefWidth());
        setPrefHeight(textArea.getPrefHeight());
    }


    public void setCorrect(boolean isCorrect){
        this.isCorrect = isCorrect;
        setStyleByCorrect();
    }

    private void rightClickHandler(MouseEvent event) {
        if(event.getButton() == MouseButton.SECONDARY){
            fireEvent(new AnswerTextRightClickEvent(this));
        }
    }


    public void setStyleByCorrect(){
        if(isCorrect){
            setCorrectStyle();
        } else {
            setWrongStyle();
        }
    }

    public void setCorrectStyle(){
        setCSS("correct-answer-text.css");
    }

    public void setWrongStyle(){
        setCSS("wrong-answer-text.css");
    }


    private void setCSS(String cssFileName){
        getStylesheets().clear();
        getStylesheets().add(ManageUtils.getPathToCSSFile(cssFileName));
    }
}
