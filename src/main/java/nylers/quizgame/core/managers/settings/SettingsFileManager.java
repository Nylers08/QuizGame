package nylers.quizgame.core.managers.settings;

import lombok.Getter;
import lombok.SneakyThrows;
import nylers.quizgame.core.managers.UserDirManager;

import java.io.File;

public class SettingsFileManager {

    @Getter private static SettingsFileManager inst;

    @Getter private File file;


    public SettingsFileManager(){
        initFile();
    }

    private void initFile(){
        File dir = UserDirManager.getInst().getDefaultDir();
        file = new File(dir, "settings.yml");
        createFile();
    }

    @SneakyThrows
    private void createFile(){
        if(file == null || file.exists()) return;
        file.createNewFile();
    }


    public static SettingsFileManager getInst(){
        if(inst == null){
            inst = new SettingsFileManager();
        }
        return inst;
    }
}
