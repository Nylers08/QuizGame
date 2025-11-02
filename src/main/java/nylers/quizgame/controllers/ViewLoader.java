package nylers.quizgame.controllers;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import lombok.Getter;
import lombok.SneakyThrows;
import nylers.quizgame.core.paths.SrcPaths;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

public class ViewLoader {

    @Getter private final String pathToFXML;
    @Getter private final FXMLLoader loader;
    private Parent root;
    private Object controller;

    public ViewLoader(Class<?> clazz, String fxmlName){
        this.pathToFXML = SrcPaths.getPathToFxml() + fxmlName + ".fxml";
        this.loader = new FXMLLoader(clazz.getResource(pathToFXML));
    }

    public void open(Event event){
        Parent parent = getRoot(); // гарантируем загрузку
        Scene scene = ((Node) event.getSource()).getScene();
        scene.setRoot(parent);

        ButtonSoundsUtil.setDefaultSounds(root);
    }

    @SneakyThrows
    public Parent getRoot(){
        if(root == null){
            root = loader.load();             // ЗАГРУЗКА ТОЛЬКО ОДИН РАЗ
            controller = loader.getController();
        }
        return root;
    }

    public Object getController(){
        getRoot(); // ensures controller is loaded
        return controller;
    }
}
