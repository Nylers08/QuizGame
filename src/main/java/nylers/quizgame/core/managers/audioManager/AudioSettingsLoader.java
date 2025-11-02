package nylers.quizgame.core.managers.audioManager;

import lombok.Getter;
import nylers.quizgame.core.managers.settings.SettingsFileManager;
import nylers.quizgame.core.managers.settings.SettingsSaver;
import nylers.quizgame.core.utils.ManageUtils;

import java.io.File;
import java.util.Map;

public class AudioSettingsLoader {

    @Getter private static AudioSettingsLoader inst;

    @Getter private File settingsFile;


    public AudioSettingsLoader(){
        this.settingsFile = SettingsFileManager.getInst().getFile();
    }


    public static AudioSettingsLoader getInst(){
        if(inst == null){
            inst = new AudioSettingsLoader();
        }
        return inst;
    }


    public AudioSettings loadSettings(){
        Map<String, Object> data = ManageUtils.getYamlDataByPath(settingsFile.getPath());

        if(data == null || data.isEmpty()) return AudioSettings.buildDefaultSettings();

        AudioSettings settings = new AudioSettings();
        settings.masterVolume = (float) ((double) data.get("master-volume"));
        settings.musicVolume = (float) ((double) data.get("music-volume"));
        settings.soundVolume = (float) ((double) data.get("sound-volume"));

        return settings;
    }
}
