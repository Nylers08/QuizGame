package nylers.quizgame.core.sceneObjects;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.text.TextAlignment;
import lombok.Getter;
import nylers.quizgame.controllers.QuestSelector;
import nylers.quizgame.controllers.QuizEditor;
import nylers.quizgame.core.point.Point;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.managers.QuizManager;
import nylers.quizgame.core.utils.ButtonSoundsUtil;
import nylers.quizgame.core.utils.ManageUtils;

public class QuizCard extends AnchorPane{

    @Getter private final String quizId;

    @Getter private final Quiz quiz;
    @Getter private Label labelDesc;
    @Getter private Label labelName;
    @Getter private Button buttonStart;
    @Getter private Button buttonChange;
    private ImageView background;

    public QuizCard(String quizId){
        this(quizId, 0, 0);
    }

    public QuizCard(String quizId, Point pos){
        this(quizId, pos.x, pos.y);
    }

    public QuizCard(String quizId, double layoutX, double layoutY){
        this.quizId = quizId;
        this.quiz = QuizManager.getInst().getOrLoadQuiz(quizId);

        initPane(layoutX, layoutY);
        setElementsToPane();
    }


    private void initPane(double layoutX, double layoutY){
        setLayoutX(layoutX);
        setLayoutY(layoutY);
        setPrefWidth(520);
        setPrefHeight(342);
    }

    private void setElementsToPane(){
        initElements();
        getChildren().addAll(background, labelDesc, labelName, buttonStart, buttonChange);
    }

    private void initElements(){
        initLabelDesc();
        initLabelName();
        initButtonStart();
        initImage();
        initButtonChange();
    }

    private void initLabelDesc(){
        labelDesc = new Label();

        labelDesc.setLayoutX(100);
        labelDesc.setLayoutY(66);
        labelDesc.setPrefWidth(320);
        labelDesc.setPrefHeight(160);
        labelDesc.setAlignment(Pos.CENTER);
        labelDesc.setTextAlignment(TextAlignment.CENTER);
        labelDesc.setWrapText(true);
        labelDesc.getStylesheets().add(ManageUtils.getPathToCSSFile("quiz-card-desc.css"));

        labelDesc.setText(quiz.getDesc());
    }

    private void initLabelName(){
        labelName = new Label();

        labelName.setLayoutX(0);
        labelName.setLayoutY(292);
        labelName.setPrefWidth(320);
        labelName.setPrefHeight(50);
        labelName.setAlignment(Pos.CENTER);
        labelName.getStylesheets().add(ManageUtils.getPathToCSSFile("quiz-card-name.css"));

        labelName.setText(quiz.getName());
    }

    private void initButtonStart(){
        buttonStart = new Button();

        buttonStart.setLayoutX(320);
        buttonStart.setLayoutY(292);
        buttonStart.setPrefWidth(200);
        buttonStart.setPrefHeight(50);
        buttonStart.getStylesheets().add(ManageUtils.getPathToCSSFile("quiz-card-button.css"));
        buttonStart.setOnAction(e -> QuestSelector.open(quizId, e));

        ButtonSoundsUtil.setDefaultSounds(buttonStart);

        buttonStart.setText("Начать");
    }

    private void initButtonChange(){
        buttonChange = new Button();

        buttonChange.setLayoutX(466);
        buttonChange.setLayoutY(0);
        buttonChange.setPrefWidth(55);
        buttonChange.setPrefHeight(55);
        buttonChange.getStylesheets().add(ManageUtils.getPathToCSSFile("buttons-main-menu.css"));
        buttonChange.setOnAction(e-> QuizEditor.open(quiz, e));

        ButtonSoundsUtil.setDefaultSounds(buttonChange);

        buttonChange.setText("⚙");
    }

    private void initImage(){
        background = new ImageView();

        background.setLayoutX(0);
        background.setLayoutY(0);
        background.setFitWidth(520);
        background.setFitHeight(292);

        Image image = quiz.getBackground();
        background.setImage(image);
    }
}
