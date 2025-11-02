package nylers.quizgame.app;

import javafx.application.Application;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.transform.Scale;
import javafx.stage.Stage;
import lombok.Getter;
import nylers.quizgame.controllers.QuizSelector;
import nylers.quizgame.core.managers.audioManager.AudioManager;
import nylers.quizgame.core.paths.SrcPaths;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.managers.QuizManager;
import nylers.quizgame.core.quiz.QuizFileScanner;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

import java.io.IOException;

public class MainMenuApplication extends Application {
    private static final Pane root = new Pane();

    @Getter private final String pathToFxml = SrcPaths.getPathToSrc() + "fxml/main-menu.fxml";

    @Override
    public void start(Stage stage) throws IOException{
        QuizManager.getInst().loadAllQuiz();
        initScene(stage);

        ButtonSoundsUtil.setDefaultSounds(root);

        AudioManager.getInst().playCycledMusic("music-1.mp3");
        QuizFileScanner quizFileScanner = QuizFileScanner.getInst();
        int i = 3;
    }

    private void initScene(Stage stage) throws IOException{
        final int initWidth = 1280;
        final int initHeight = 720;

        Pane controller = FXMLLoader.load(getClass().getResource(pathToFxml)); //initial view
        controller.setPrefWidth(initWidth);
        controller.setPrefHeight(initHeight);
        root.getChildren().add(controller);

        final Scene scene = new Scene(root, initWidth, initHeight);

        stage.show();
        stage.setScene(scene);
        stage.setResizable(true);

        initScalable(root, scene, initWidth, initHeight);
    }

    private void initScalable(Pane root, Scene scene, int width, int height){
        scene.rootProperty().addListener(new ChangeListener<Parent>() {
            @Override
            public void changed(ObservableValue<? extends Parent> arg0, Parent oldValue, Parent newValue) {
                scene.rootProperty().removeListener(this);
                scene.setRoot(root);
                ((Region) newValue).setPrefWidth(width);
                ((Region) newValue).setPrefHeight(height);
                root.getChildren().clear();
                root.getChildren().add(newValue);
                scene.rootProperty().addListener(this);
            }
        });

        Scale scale = new Scale(1, 1, 0, 0);
        scale.xProperty().bind(root.widthProperty().divide(width));
        scale.yProperty().bind(root.heightProperty().divide(height));
        root.getTransforms().add(scale);
    }

    public static void main(String[] args) {
        launch();
    }


}