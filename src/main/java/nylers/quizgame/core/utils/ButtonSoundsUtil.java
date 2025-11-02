package nylers.quizgame.core.utils;

import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.media.AudioClip;
import lombok.Getter;
import nylers.quizgame.core.managers.audioManager.AudioManager;

public class ButtonSoundsUtil {

    @Getter private static final String defaultHover = "btn-click-1.mp3";
    @Getter private static final String defaultClick = "btn-click-1.mp3";
    @Getter private static final AudioManager audioManager = AudioManager.getInst();

    public static void setDefaultSounds(Parent parent){
        setSoundsRecursively(parent, defaultHover, defaultClick);
    }

    public static void setDefaultSounds(Button button){
        button.setOnMouseEntered(event->audioManager.playSound(defaultHover));
        button.setOnMouseClicked(event->audioManager.playSound(defaultClick));
    }

    public static void setSoundsRecursively(Parent parent, String hover, String click){
        for (Node node : parent.getChildrenUnmodifiable()){
            if(node instanceof Button btn){
                btn.setOnMouseEntered(event->audioManager.playSound(hover));
                btn.setOnMouseClicked(event->audioManager.playSound(click));
            } else if (node instanceof Parent p) {
                setSoundsRecursively(p, hover, click);
            }
        }
    }
}
