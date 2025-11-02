package nylers.quizgame.controllers;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.layout.AnchorPane;
import lombok.Getter;
import nylers.quizgame.core.point.Point;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.quiz.QuizFileScanner;
import nylers.quizgame.core.quiz.saver.QuizSaver;
import nylers.quizgame.core.sceneObjects.QuizCard;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

import java.util.ArrayList;

public class QuizSelector {

    @Getter private static ViewLoader viewLoader =
            new ViewLoader(QuizSelector.class, "quiz-selector");


    @FXML private AnchorPane paneQuizCards;

    @Getter private Point currentPos;
    @Getter private final Point startPos = new Point(20,80);
    @Getter private final Point stepCard = new Point(685, 372);
    @Getter private final int maxCardInH = 2;

    @FXML
    public void initialize(){
        initQuizCards();

    }

    private void initQuizCards(){
        ArrayList<String> quizIds = QuizFileScanner.getInst().getCopyQuizIds();
        currentPos = new Point(startPos);

        int i = 0;
        for (String quizId : quizIds){
            QuizCard card = new QuizCard(quizId, currentPos);
            paneQuizCards.getChildren().add(card);

            moveCurrentPos(i);
            i++;
        }
    }

    private void moveCurrentPos(int i){
        if(i%maxCardInH==1){
            currentPos.x = startPos.x;
            currentPos.y += stepCard.y;
        } else {
            currentPos.x += stepCard.x;
        }
    }

    @FXML
    public void toMainMenu(Event event){
        MainMenu.getViewLoader().open(event);
    }

    @FXML
    public void createNewQuiz(Event event){
        Quiz quiz = new Quiz();
        QuizSaver.save(quiz);

        QuizEditor.open(quiz, event);
    }
}
