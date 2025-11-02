package nylers.quizgame.controllers;

import javafx.application.Platform;
import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import lombok.Getter;
import nylers.quizgame.core.builders.ImagesScrollBuilder;
import nylers.quizgame.core.builders.quizEditor.SelectorQuestPaneBuilder;
import nylers.quizgame.core.events.AnswerTextRightClickEvent;
import nylers.quizgame.core.events.ImageBtnClickEvent;
import nylers.quizgame.core.events.SelectEditQuestClickEvent;
import nylers.quizgame.core.managers.FileChooserManager;
import nylers.quizgame.core.managers.QuizManager;
import nylers.quizgame.core.managers.UserDirManager;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.quiz.Quest;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.quiz.saver.QuizSaver;
import nylers.quizgame.core.sceneObjects.ImageViewBtn;
import nylers.quizgame.core.sceneObjects.answerTextArea.AnswerTextArea;
import nylers.quizgame.core.utils.ButtonSoundsUtil;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class QuizEditor {

    @Getter private static ViewLoader viewLoader =
        new ViewLoader(QuizEditor.class, "quiz-editor");

    @Getter private static Quiz quiz;
    @Getter private static Quest currentQuest;
    @Getter private static ImageViewBtn currentImage;

    @FXML private Button currentQuestNum;

    @FXML private ScrollPane questsPanel;
    @FXML private TextField quizNameText;
    @FXML private TextArea quizDescArea;

    @FXML private TextArea questTextArea;
    @FXML private AnchorPane answerTextPane;

    @FXML private ScrollPane imagesScrollPane;

    @FXML private ImageView quizBackground;
    @FXML private ImageView questBackground;


    public static void open(Quiz _quiz, Event event){
        quiz = _quiz;

        viewLoader.open(event);
        ((QuizEditor) viewLoader.getController()).initialize();
    }

    public static void open(String quizId, Event event){
        Quiz _quiz = QuizManager.getInst().getOrLoadQuiz(quizId);
        open(_quiz, event);
    }


    public void initialize(){
        initQuestsPanel();
        initImagesPane();

        listenerSelectQuest();
        listenerAnswerClick();
        listenerImageClick();

        initQuizTexts();
        selectFirstQuest();

    }


    private void selectFirstQuest(){
        selectQuest(1);
    }

    private void selectQuest(int num){
        save();

        currentQuest = quiz.getQuest(num);
        initQuestsElements();
        initBackgrounds();
    }


    private void initQuizTexts(){
        quizNameText.setText(quiz.getName());
        quizDescArea.setText(quiz.getDesc());
    }

    private void initQuestsElements(){
        questTextArea.setText(currentQuest.getText());
        currentQuestNum.setText(String.valueOf(currentQuest.getNumber()));
        initAnswerTextPane();
    }

    private void initAnswerTextPane(){
        int correctNumAnswer = currentQuest.getCorrectNumAnswer();
        int i = 1;

        ArrayList<AnswerTextArea> children = new ArrayList<>();

        for (Node node : answerTextPane.getChildren()){
            if(!(node instanceof TextArea textArea)) return;

            String answerText = currentQuest.getAnswer(i);
            boolean isCorrect = (correctNumAnswer == i);
            AnswerTextArea answerTextField = new AnswerTextArea(i, answerText, isCorrect, textArea);
            children.add(answerTextField);
            i++;
        }

        answerTextPane.getChildren().clear();
        answerTextPane.getChildren().addAll(children);
    }

    private void initQuestsPanel(){
        questsPanel.setContent(SelectorQuestPaneBuilder.build(quiz));
    }

    private void initImagesPane(){
        double width = imagesScrollPane.getPrefWidth() - 14;
        AnchorPane pane = ImagesScrollBuilder.build(width);
        imagesScrollPane.setContent(pane);
    }

    private void initBackgrounds(){
        quizBackground.setImage(quiz.getBackground());
        questBackground.setImage(currentQuest.getBackground());
    }


    private void listenerSelectQuest(){
        questsPanel.addEventHandler(SelectEditQuestClickEvent.SELECT_QUEST_CLICK, this::selectQuestHandler);
    }

    private void selectQuestHandler(SelectEditQuestClickEvent event){
        save();
        selectQuest(event.getSourceButton().getQuest().getNumber());
    }


    private void listenerAnswerClick(){
        answerTextPane.addEventHandler(AnswerTextRightClickEvent.ANSWER_TEXT_RIGHT_CLICKED, this::answerClickHandler);
    }

    private void answerClickHandler(AnswerTextRightClickEvent event){
        int numberAnswer = event.getSourceArea().getNumber();
        currentQuest.setCorrectNumAnswer(numberAnswer);

        save();
        initAnswerTextPane();
    }


    private void listenerImageClick(){
        imagesScrollPane.addEventHandler(ImageBtnClickEvent.IMAGE_BTN_CLICK, this::imageClickHandler);
    }

    private void imageClickHandler(ImageBtnClickEvent event){
        selectImage(event.getSourceButton());
    }

    private void selectImage(ImageViewBtn imageViewBtn){
        if(currentImage != null){
            currentImage.setDefaultCSS();
        }
        currentImage = imageViewBtn;
        currentImage.setSelectCSS();
    }

    private void selectImage(String name){
        AnchorPane pane = (AnchorPane) imagesScrollPane.getContent();
        for (Node node : pane.getChildren()){
            if(!(node instanceof ImageViewBtn imageViewBtn)) continue;

            if(imageViewBtn.getImage().getName() == name){
                currentImage = imageViewBtn;
                break;
            }
        }
    }


    public void save(){
        initQuestsPanel();
        applyQuizParams();
        applyCurrentQuest();

        QuizSaver.save(quiz);
    }


    public void applyQuizParams(){
        quiz.setName(quizNameText.getText());
        quiz.setDesc(quizDescArea.getText());
    }

    public void applyCurrentQuest(){
        if(currentQuest == null) return;
        saveAnswersToQuest();
        saveTextToQuest();
    }

    public void saveAnswersToQuest(){
        Map<Integer, String> answerMap = new HashMap<>();

        int i = 1;
        for(Node node : answerTextPane.getChildren()){
            if(!(node instanceof AnswerTextArea answer)) continue;
            answerMap.put(i, answer.getText());
            i++;
        }

        if(answerMap.isEmpty()) return;
        currentQuest.setAnswers(answerMap);
    }

    public void saveTextToQuest(){
        String questText = questTextArea.getText();
        currentQuest.setText(questText);
    }


    @FXML
    public void addQuest(){
        int number = quiz.getCountQuest()+1;
        quiz.addQuest(new Quest(number));
        selectQuest(number);
    }

    @FXML
    public void removeCurrentQuest(){
        if(quiz.getCountQuest() == 1) return;

        int currentNum = currentQuest.getNumber();
        quiz.removeQuest(currentNum);

        int numberNext = identifyNextQuest(currentNum);
        selectQuest(numberNext);
    }

    private int identifyNextQuest(int currentNum){
        int countQuest = quiz.getCountQuest();
        if(currentNum < countQuest) return currentNum;
        return countQuest;
    }

    @FXML
    public void changeQuestBackground(){
        if(currentImage == null) return;
        currentQuest.setBackground(currentImage.getImage());
        initBackgrounds();
    }

    @FXML
    public void changeQuizBackground(){
        if(currentImage == null) return;
        quiz.setBackground(currentImage.getImage());
        initBackgrounds();
    }

    @FXML
    public void chooseImages(Event event){
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        NamedImage image = FileChooserManager.openImgChooser(stage);
        initImagesPane();

        selectImage(image.getName());
    }

    @FXML
    public void deleteImage(){
        if(currentImage == null) return;

        File dir = UserDirManager.getInst().getImagesDir();
        String imgPath = dir.getPath() + currentImage.getImage().getName();
        File img = new File(imgPath);
        img.delete();

        ImageManager.getInst().loadAllImages();
        initImagesPane();
    }

    @FXML
    public void toQuizSelector(Event event){
        save();
        QuizSelector.getViewLoader().open(event);
        ((QuizSelector) QuizSelector.getViewLoader().getController()).initialize();
    }
}
