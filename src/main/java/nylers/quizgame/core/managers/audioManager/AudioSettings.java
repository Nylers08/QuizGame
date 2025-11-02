package nylers.quizgame.core.managers.audioManager;

public class AudioSettings {

    public float masterVolume;
    public float musicVolume;
    public float soundVolume;


    public static AudioSettings buildDefaultSettings(){
        AudioSettings settings = new AudioSettings();
        settings.masterVolume = 0.5f;
        settings.musicVolume = 0.1f;
        settings.soundVolume = 0.5f;

        return settings;
    }
}
