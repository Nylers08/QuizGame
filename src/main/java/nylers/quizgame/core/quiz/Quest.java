package nylers.quizgame.core.quiz;

import javafx.scene.image.Image;
import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.managers.imageManger.NamedImage;
import nylers.quizgame.core.paths.SrcPaths;

import java.util.Map;

public class Quest {

    @Getter @Setter private int number;
    @Getter @Setter private NamedImage background;

    @Getter @Setter private String text;
    @Getter @Setter private int correctNumAnswer;
    @Getter @Setter private Map<Integer, String> answers;
    @Getter @Setter AnswerStatus answerStatus = AnswerStatus.NOTHING;

    public Quest(int number, NamedImage background, String text, int correctNumAnswer, Map<Integer, String> answers) {
        this.number = number;
        this.background = background;
        this.text = text;
        this.correctNumAnswer = correctNumAnswer;
        this.answers = answers;
    }

    public Quest(int number){
        this(
                number,
                SrcPaths.getDefaultImage(),
                "Вопрос",
                1,
                DefaultQuestAnswers.getDefaultQuestAnswers()
                );
    }

    public String getAnswer(int number){
        return answers.get(number);
    }

    public String getCorrectAnswer(){
        return answers.get(correctNumAnswer);
    }
}
