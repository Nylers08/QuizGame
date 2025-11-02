package nylers.quizgame.core.events;

import javafx.event.Event;
import javafx.event.EventType;
import lombok.Getter;
import nylers.quizgame.core.sceneObjects.ImageViewBtn;

public class ImageBtnClickEvent extends Event {

    public static final EventType<ImageBtnClickEvent> IMAGE_BTN_CLICK = new EventType<>(Event.ANY, "IMAGE_BTN_CLICK");

    @Getter
    private final ImageViewBtn sourceButton;

    public ImageBtnClickEvent(ImageViewBtn sourceButton){
        super(IMAGE_BTN_CLICK);
        this.sourceButton = sourceButton;
    }
}
