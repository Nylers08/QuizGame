package nylers.quizgame.core.quiz;

import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;

import java.util.HashMap;
import java.util.Map;

public class Quiz {

    @Getter private final String id;
    @Getter @Setter private String name;
    @Getter @Setter private String desc;
    @Getter @Setter private NamedImage background;

    @Getter private Map<Integer, Quest> questions;

    public Quiz(String id, String name, String desc, NamedImage background, Map<Integer, Quest> questions) {
        this.id = id;
        this.name = name;
        this.desc = desc;
        this.background = background;
        this.questions = questions;
    }

    public Quiz(){
        this(
                generateId(),
                "Название викторины",
                "Описание викторины",
                ImageManager.getInst().getImage("img3-228337.png"),
                DefaultQuestions.getDefaultQuestions()
        );
    }

    private static String generateId(){
        int countQuiz = QuizFileScanner.getInst().getCountQuiz();
        int numQuiz = countQuiz+1;
        return "quiz" + numQuiz;
    }


    public Quest getQuest(int number){
        return questions.get(number);
    }

    public int getCountQuest(){
        return questions.size();
    }


    public void setStatus(int numQuest, AnswerStatus status){
        questions.get(numQuest).setAnswerStatus(status);
    }

    public void clearAllStatus(){
        for (Quest quest : questions.values()){
            quest.setAnswerStatus(AnswerStatus.NOTHING);
        }
    }

    public void removeQuest(int numQuest){
        Map<Integer, Quest> newQuestions = new HashMap<>();
        for (int i = 1, j = 1; i <= questions.size(); i++) {
            if(i == numQuest) continue;
            Quest quest = questions.get(i);
            quest.setNumber(j);
            newQuestions.put(j, quest);
            j++;
        }

        questions = newQuestions;
    }

    public void addQuest(Quest quest){
        questions.put(quest.getNumber(), quest);
    }
}
