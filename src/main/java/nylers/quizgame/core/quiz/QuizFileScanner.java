package nylers.quizgame.core.quiz;

import lombok.SneakyThrows;
import nylers.quizgame.core.managers.UserDirManager;
import nylers.quizgame.core.paths.SrcPaths;
import nylers.quizgame.core.utils.ManageUtils;

import java.io.File;
import java.util.ArrayList;
import java.util.Map;

public class QuizFileScanner {

    private static QuizFileScanner inst;


    private final ArrayList<String> quizIds = new ArrayList<>();

    public QuizFileScanner(){
        loadQuizIds();
    }

    public static QuizFileScanner getInst(){
        if(inst == null){
            inst = new QuizFileScanner();
        }
        return inst;
    }


    public ArrayList<String> getCopyQuizIds(){
        return new ArrayList<>(quizIds);
    }

    public int getCountQuiz(){
        return quizIds.size();
    }


    public void loadQuizIds(){
        File[] yamls = getYamlsFromSaves();
        ArrayList<String> ids = fetchQuizIds(yamls);

        quizIds.clear();
        quizIds.addAll(ids);
    }

    @SneakyThrows
    private File[] getYamlsFromSaves(){
        File folder = UserDirManager.getInst().getQuizDir();
        return folder.listFiles((dir, name) -> name.endsWith(".yml"));
    }

    private ArrayList<String> fetchQuizIds(File[] files){
        ArrayList<String> ids = new ArrayList<>();
        for (File file : files){
            if(!isQuizFile(file)) continue;
            ids.add(ManageUtils.fetchFileNameWithoutExt(file));
        }

        return ids;
    }

    private boolean isQuizFile(File file){
        if(!file.getName().endsWith(".yml")) return false;
        return existCorrectSections(file);
    }

    private boolean existCorrectSections(File file){
        Map<String, Object> yamlData = ManageUtils.getYamlDataByPath(buildPathToFile(file.getName()));
        return (yamlData.containsKey("meta") && yamlData.containsKey("questions"));
    }

    private String buildPathToFile(String quizId){
        File dir = UserDirManager.getInst().getQuizDir();
        return dir.getPath() + "/" + quizId;
    }
}
