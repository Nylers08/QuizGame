package nylers.quizgame.core.managers;

import lombok.Getter;

import java.io.File;

public class UserDirManager {

    private static UserDirManager inst;

    @Getter private static String defaultPath = "QuizGame/";
    @Getter private static String imagesPath = defaultPath+"images/";
    @Getter private static String quizPath = defaultPath+"quiz/";

    @Getter private String userPath = System.getProperty("user.home");

    @Getter private File defaultDir;
    @Getter private File imagesDir;
    @Getter private File quizDir;

    public UserDirManager(){
        this.defaultDir = new File(userPath, defaultPath);
        if(!defaultDir.exists()) defaultDir.mkdirs();

        this.imagesDir = new File(userPath, imagesPath);
        if(!imagesDir.exists()) imagesDir.mkdirs();

        this.quizDir = new File(userPath, quizPath);
        if(!quizDir.exists()) quizDir.mkdirs();
    }

    public static UserDirManager getInst(){
        if(inst == null){
            inst = new UserDirManager();
        }
        return inst;
    }

}
