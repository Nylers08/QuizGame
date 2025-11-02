package nylers.quizgame.core.sceneObjects.editQuestBtn;

import javafx.scene.control.Button;
import nylers.quizgame.core.events.SelectEditQuestClickEvent;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.utils.ButtonSoundsUtil;
import nylers.quizgame.core.utils.ManageUtils;

public class SelectEditQuestBtn extends AbstractEditQuestBtn {

    public SelectEditQuestBtn(Quest quest, double width, double height, double x, double y) {
        super(quest, width, height, x, y);
        setEvent(new SelectEditQuestClickEvent(this));
        setTextFromQuest();
        ButtonSoundsUtil.setDefaultSounds(this);
    }

    public SelectEditQuestBtn(Quest quest){
        this(quest, 310, 80, 0, 0);

        setCSS("button-quest-edit.css");
    }

    public SelectEditQuestBtn(Quest quest, Button button) {
        this(quest, button.getPrefWidth(), button.getHeight(), button.getLayoutX(), button.getLayoutY());
    }

    private void setTextFromQuest(){
        String text = quest.getNumber() + ". " + quest.getText();
        setText(text);
    }

    private void setCSS(String cssFileName){
        getStylesheets().clear();
        getStylesheets().add(ManageUtils.getPathToCSSFile(cssFileName));
    }
}
