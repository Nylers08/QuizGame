package nylers.quizgame.core.sceneObjects;

import javafx.event.Event;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import lombok.Getter;
import nylers.quizgame.core.events.ImageBtnClickEvent;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.utils.ManageUtils;

public class ImageViewBtn extends Button {

    @Getter private NamedImage image;
    @Getter private ImageView imageView = new ImageView();
    private double formatMult = (double) 16/9;

    public ImageViewBtn(NamedImage image, double width, double x, double y){
        this.image = image;

        setPrefWidth(width);
        setPrefHeight(calcHeight(width));

        setLayoutX(x);
        setLayoutY(y);

        setGraphic(imageView);
        setDefaultCSS();

        setOnAction(this::click);

        setImage(image);
    }

    public ImageViewBtn(String imgName, double width, double x, double y){
        this(ImageManager.getInst().getImage(imgName), width, x, y);
    }

    private void click(Event event){
        fireEvent(new ImageBtnClickEvent(this));
    }


    private double calcHeight(double width){
        return (width/formatMult);
    }

    public void setImage(Image image){
        imageView.setImage(image);
        imageView.setFitWidth(getPrefWidth());
        imageView.setFitHeight(getPrefHeight());
    }


    public void setDefaultCSS(){
        setCSS("image-view-btn.css");
    }

    public void setSelectCSS(){
        setCSS("selected-image-view-btn.css");
    }

    private void setCSS(String cssFileName){
        getStylesheets().clear();
        getStylesheets().add(ManageUtils.getPathToCSSFile(cssFileName));
    }
}
