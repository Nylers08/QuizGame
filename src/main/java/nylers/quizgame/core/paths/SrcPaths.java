package nylers.quizgame.core.paths;

import javafx.scene.image.Image;
import lombok.Getter;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;

import java.io.IOException;

public class SrcPaths {

    @Getter private static final String pathToSrc = "/nylers/quizgame/";
    @Getter private static final String pathToFxml = pathToSrc + "fxml/";
    @Getter private static final String pathToImage = pathToSrc + "img/";
    @Getter private static final String pathToCSS = pathToSrc + "css/";
    @Getter private static final String pathToQuiz = pathToSrc + "quiz/";
    @Getter private static final String pathToSounds = pathToSrc + "sounds/";

    @Getter private static final NamedImage defaultImage;

    static {
        defaultImage = ImageManager.getInst().getImageFromSrc("royalty-background.png");
    }


}
