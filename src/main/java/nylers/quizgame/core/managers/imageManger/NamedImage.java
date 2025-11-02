package nylers.quizgame.core.managers.imageManger;

import javafx.scene.image.Image;
import lombok.Getter;

import java.io.File;
import java.net.URL;
import java.nio.file.Paths;

public class NamedImage extends Image {

    @Getter private String name;

    public NamedImage(URL url){
        super(url.toExternalForm());
        this.name = new java.io.File(url.getPath()).getName();
    }

    public NamedImage(String path) {
        super(new File(path).toURI().toString());
        this.name = Paths.get(path).getFileName().toString();
    }

}
