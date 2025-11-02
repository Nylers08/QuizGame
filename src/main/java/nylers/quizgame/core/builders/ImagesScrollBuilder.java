package nylers.quizgame.core.builders;

import javafx.scene.layout.AnchorPane;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.sceneObjects.ImageViewBtn;

public class ImagesScrollBuilder {

    public static AnchorPane build(double width){
        AnchorPane pane = new AnchorPane();

        double currentY = 0;

        for(NamedImage image : ImageManager.getInst().getAllImages()) {
            ImageViewBtn btn = new ImageViewBtn(image, width, 0, currentY);
            pane.getChildren().add(btn);
            double heightBtn = btn.getPrefHeight()+6;
            currentY+=heightBtn;
        }

        return pane;
    }
}
