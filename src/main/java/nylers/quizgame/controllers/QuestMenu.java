package nylers.quizgame.controllers;

import com.almasb.fxgl.audio.Audio;
import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import lombok.Getter;
import nylers.quizgame.core.anims.LabelAnim;
import nylers.quizgame.core.events.AnswerBtnClickEvent;
import nylers.quizgame.core.managers.audioManager.AudioManager;
import nylers.quizgame.core.quiz.AnswerStatus;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.sceneObjects.AnswerBtn;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

import java.util.*;

public class QuestMenu {


    @Getter private static ViewLoader viewLoader =
            new ViewLoader(QuestMenu.class, "quest-menu");


    @Getter private static Quest quest;

    @FXML private ImageView background;
    @FXML private Label textLabel;
    @FXML private AnchorPane buttonsPane;


    public static void open(Quest _quest, Event event){
        quest = _quest;

        viewLoader.open(event);
        ((QuestMenu) viewLoader.getController()).initialize();
    }


    @FXML
    public void initialize(){
        initObjects();
        listenerAnswerClick();

    }

    private void initObjects(){
        initButtons();
        textLabel.setText(quest.getText());
        background.setImage(quest.getBackground());
    }

    private void initButtons(){
        Set<Node> answerBtns = new HashSet<>();

        int i = 1;
        for (Node node : buttonsPane.getChildren()){
            if(!(node instanceof Button btn)) continue;

            AnswerBtn answerBtn = buildAnswerBtn(btn, i);
            answerBtns.add(answerBtn);
            i++;
        }

        setChildrenToButtonsPane(answerBtns);
    }

    private AnswerBtn buildAnswerBtn(Button btn, int numAnswer){
        int correctNumAnswer = quest.getCorrectNumAnswer();

        String text = quest.getAnswer(numAnswer);
        boolean isCorrect = correctNumAnswer == numAnswer;
        return AnswerBtn.replaceButton(btn, text, isCorrect);
    }

    private void setChildrenToButtonsPane(Collection<? extends Node> children){
        buttonsPane.getChildren().clear();
        buttonsPane.getChildren().addAll(children);
    }


    private void listenerAnswerClick(){
        buttonsPane.addEventHandler(AnswerBtnClickEvent.ANSWER_CLICKED, this::answerEventHandler);
    }

    private void answerEventHandler(AnswerBtnClickEvent event){
        boolean isCorrect = event.getSourceButton().isCorrect();

        playAnimAnswerBtn();
        playAnimTextLabel(isCorrect);
        playSound(isCorrect);
        setQuestStatus(isCorrect);
    }

    private void playAnimAnswerBtn(){
        for (Node node : buttonsPane.getChildren()){
            if(!(node instanceof AnswerBtn btn)) continue;
            btn.playAnim();
        }
    }

    private void playAnimTextLabel(boolean isCorrect){
        if(isCorrect){
            LabelAnim.playCorrect(textLabel);
        } else {
            LabelAnim.playWrong(textLabel);
        }
    }

    private void playSound(boolean isCorrect){
        if(isCorrect){
            AudioManager.getInst().playSound("correct-sound.mp3");
        } else {
            AudioManager.getInst().playSound("wrong-sound-2.mp3");
        }
    }

    private void setQuestStatus(boolean isCorrect){
        AnswerStatus status;
        if(isCorrect){
            status = AnswerStatus.CORRECT;
        } else {
            status = AnswerStatus.WRONG;
        }
        quest.setAnswerStatus(status);
    }


    @FXML
    public void toQuestSelector(Event event){
        QuestSelector.getViewLoader().open(event);
        ((QuestSelector) QuestSelector.getViewLoader().getController()).initialize();
    }
}
