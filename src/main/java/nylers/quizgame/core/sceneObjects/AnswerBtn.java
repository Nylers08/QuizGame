package nylers.quizgame.core.sceneObjects;

import javafx.event.Event;
import javafx.scene.control.Button;
import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.anims.BtnAnim;
import nylers.quizgame.core.events.AnswerBtnClickEvent;
import nylers.quizgame.core.utils.ButtonSoundsUtil;
import nylers.quizgame.core.utils.ManageUtils;

public class AnswerBtn extends Button {

    @Setter @Getter
    private boolean isCorrect = false;

    @Getter @Setter
    private boolean clickable = true;

    public AnswerBtn(String text, boolean isCorrect){
        setText(text);
        this.isCorrect = isCorrect;

        init();
    }


    public static AnswerBtn replaceButton(Button button, String text, boolean isCorrect){
        AnswerBtn answerBtn = new AnswerBtn(text, isCorrect);

        answerBtn.setLayoutX(button.getLayoutX());
        answerBtn.setLayoutY(button.getLayoutY());
        answerBtn.setPrefWidth(button.getPrefWidth());
        answerBtn.setPrefHeight(button.getPrefHeight());
        answerBtn.setAlignment(button.getAlignment());
        answerBtn.setTextAlignment(button.getTextAlignment());
        answerBtn.setCursor(button.getCursor());

        return answerBtn;
    }



    private void init(){
        setDefaultStyle();
        setOnAction(this::click);
        setWrapText(true);

        ButtonSoundsUtil.setDefaultSounds(this);
    }


    private void click(Event event){
        if(!clickable) return;
        fireEvent(new AnswerBtnClickEvent(this));
    }


    public void setCSS(String cssFileName){
        getStylesheets().clear();
        getStylesheets().add(ManageUtils.getPathToCSSFile(cssFileName));
    }

    public void setDefaultStyle(){
        setCSS("btn-answers.css");
    }


    public void playAnim(){
        clickable = false;
        if(isCorrect){
            playCorrectAnim();
        } else {
            playWrongAnim();
        }
    }

    public void playCorrectAnim(){
        BtnAnim.playCorrect(this);
        //setCSS("correct-barrel-button.css");
    }

    public void playWrongAnim(){
        BtnAnim.playWrong(this);
        //setCSS("wrong-barrel-button.css");
    }
}
