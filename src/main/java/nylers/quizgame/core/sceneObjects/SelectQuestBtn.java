package nylers.quizgame.core.sceneObjects;

import javafx.event.Event;
import javafx.scene.control.Button;
import lombok.Getter;
import nylers.quizgame.controllers.QuestMenu;
import nylers.quizgame.core.managers.QuizManager;
import nylers.quizgame.core.point.Point;
import nylers.quizgame.core.quiz.AnswerStatus;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.utils.ManageUtils;

public class SelectQuestBtn extends Button {

    @Getter private final Quest quest;

    public SelectQuestBtn(String quizId, int numQuest, Point pos, double radius){
        this(
                QuizManager.getInst().getOrLoadQuiz(quizId).getQuest(numQuest),
                pos,
                radius
        );
    }

    public SelectQuestBtn(Quest quest, Point pos, double radius){
        this.quest = quest;
        initBtn(pos, radius);
        setOnAction(this::click);
    }

    private void initBtn(Point pos, double radius){
        setPrefSize(radius, radius);
        setLayoutX(pos.x);
        setLayoutY(pos.y);
        setText(String.valueOf(quest.getNumber()));
        setStatusStyle();
    }

    public void setStatusStyle(){
        AnswerStatus answerStatus = quest.getAnswerStatus();
        switch (answerStatus){
            case NOTHING:
                setDefaultCSS();
                break;
            case CORRECT:
                setCorrectCSS();
                break;
            case WRONG:
                setWrongCSS();
                break;
        }
    }

    private void setCSS(String cssFileName){
        getStylesheets().clear();
        getStylesheets().add(ManageUtils.getPathToCSSFile(cssFileName));
    }

    public void setDefaultCSS(){
        setCSS("barrel-button.css");
    }

    public void setCorrectCSS(){
        setCSS("correct-barrel-button.css");
    }

    public void setWrongCSS(){
        setCSS("wrong-barrel-button.css");
    }


    private void click(Event event){
        toQuest(event);
    }

    private void toQuest(Event event){
        QuestMenu.open(quest, event);
    }
}
