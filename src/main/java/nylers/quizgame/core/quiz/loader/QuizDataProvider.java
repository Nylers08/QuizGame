package nylers.quizgame.core.quiz.loader;

import nylers.quizgame.core.managers.UserDirManager;
import nylers.quizgame.core.paths.SrcPaths;
import nylers.quizgame.core.utils.ManageUtils;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class QuizDataProvider {

    private static QuizDataProvider inst;
    private final String pathToFiles = SrcPaths.getPathToSrc() + "quiz/";
    private final String fileFormat = ".yml";

    private final Map<String, Map<String, Object>> quizDataMap = new HashMap<>();


    public static QuizDataProvider getInst(){
        if(inst == null){
            inst = new QuizDataProvider();
        }
        return inst;
    }


    public Map<String, Object> getQuizData(String quizId){
        if(!quizDataMap.containsKey(quizId)){
            loadQuizDataToMap(quizId);
        }
        return quizDataMap.get(quizId);
    }

    private void loadQuizDataToMap(String quizId){
        String path = buildPathToFile(quizId);
        Map<String, Object> quizData = ManageUtils.getYamlDataByPath(path);
        quizDataMap.put(quizId, quizData);
    }

    private String buildPathToFile(String quizId){
        File dir = UserDirManager.getInst().getQuizDir();
        return dir.getPath() + "/" + quizId + fileFormat;
    }

}
