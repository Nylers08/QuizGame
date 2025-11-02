package nylers.quizgame.core.managers.settings;

import lombok.Getter;
import lombok.SneakyThrows;
import nylers.quizgame.core.managers.audioManager.AudioManager;
import nylers.quizgame.core.managers.audioManager.AudioSettings;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileWriter;
import java.util.HashMap;
import java.util.Map;

public class SettingsSaver {

    @Getter private static SettingsSaver inst;


    @Getter private AudioManager audioManager = AudioManager.getInst();

    @Getter private File settingsFile;


    public SettingsSaver(){
        this.settingsFile = SettingsFileManager.getInst().getFile();
    }


    public static SettingsSaver getInst(){
        if(inst == null){
            inst = new SettingsSaver();
        }
        return inst;
    }


    @SneakyThrows
    public void save(){
        Map<String, Object> data = buildData();

        FileWriter fileWriter = new FileWriter(settingsFile);
        Yaml yaml = new Yaml();
        yaml.dump(data, fileWriter);
    }

    private Map<String, Object> buildData(){
        Map<String, Object> data = buildAudioData();
        return data;
    }

    private Map<String, Object> buildAudioData(){
        Map<String, Object> data = new HashMap<>();

        AudioSettings settings = audioManager.getSettings();

        data.put("master-volume", settings.masterVolume);
        data.put("music-volume", settings.musicVolume);
        data.put("sound-volume", settings.soundVolume);

        return data;
    }
}
