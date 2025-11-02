package nylers.quizgame.controllers;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import lombok.Getter;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

public class MainMenu {

    @Getter private static ViewLoader viewLoader =
            new ViewLoader(MainMenu.class, "main-menu");

    @FXML
    public void initialize(){

    }

    @FXML
    public void toQuizSelector(Event event){
        QuizSelector.getViewLoader().open(event);
    }

    @FXML
    public void toSettings(Event event){
        Settings.getViewLoader().open(event);
    }

    @FXML
    public void exitApp(Event event){
        Stage stage = (Stage) ((Button) event.getSource()).getScene().getWindow();
        stage.close();
    }
}
