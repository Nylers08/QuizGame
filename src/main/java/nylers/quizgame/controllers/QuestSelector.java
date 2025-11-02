package nylers.quizgame.controllers;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import lombok.Getter;
import nylers.quizgame.core.managers.QuizManager;
import nylers.quizgame.core.builders.questsSelector.QuestSelectorBuilder;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

public class QuestSelector {

    @Getter private final static ViewLoader viewLoader =
            new ViewLoader(QuestSelector.class, "quest-selector");

    @Getter private static String quizId;
    @Getter private static Quiz quiz;

    @FXML private ImageView background;
    @FXML private ScrollPane paneForBtns;


    public static void open(String _quizId, Event event){
        quizId = _quizId;
        quiz = QuizManager.getInst().getOrLoadQuiz(quizId);

        viewLoader.open(event);
        ((QuestSelector) viewLoader.getController()).initialize();
    }

    @FXML
    public void initialize(){
        setBtnQuestSelectors();

        background.setImage(quiz.getBackground());
    }

    private void setBtnQuestSelectors(){
        AnchorPane pane = QuestSelectorBuilder.getInst().buildPane(quiz.getQuestions());
        paneForBtns.setContent(pane);
    }

    @FXML
    public void toQuizSelector(Event event){
        QuizSelector.getViewLoader().open(event);
    }

    @FXML
    public void restartAnswerStatus(){
        quiz.clearAllStatus();
        setBtnQuestSelectors();
    }
}
