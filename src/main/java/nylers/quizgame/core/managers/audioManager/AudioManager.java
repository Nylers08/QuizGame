package nylers.quizgame.core.managers.audioManager;

import com.almasb.fxgl.audio.Music;
import com.almasb.fxgl.audio.Sound;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.paths.SrcPaths;

import java.io.File;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

public class AudioManager {

    private static AudioManager inst;

    private Map<String, MediaPlayer> musics = new HashMap<>();
    private Map<String, AudioClip> sounds = new HashMap<>();

    @Getter @Setter
    private AudioSettings settings;


    public AudioManager(){
        this.settings = AudioSettingsLoader.getInst().loadSettings();
    }


    public static AudioManager getInst(){
        if(inst == null){
            inst = new AudioManager();
        }
        return inst;
    }


    public void playCycledMusic(String name){
        MediaPlayer music = getMusic(name);
        if(music == null) return;
        music.setVolume(calcVolume(settings.musicVolume));

        music.setCycleCount(MediaPlayer.INDEFINITE);
        music.play();
    }

    public void playMusic(String name){
        MediaPlayer music = getMusic(name);
        if(music == null) return;
        music.setVolume(calcVolume(settings.musicVolume));

        music.play();
    }

    public MediaPlayer getMusic(String name){
        if(!musics.containsKey(name)) loadMusic(name);
        return musics.get(name);
    }

    private void loadMusic(String name){
        URL url = getClass().getResource(SrcPaths.getPathToSounds() + name);
        Media media = new Media(url.toString());

        MediaPlayer music = new MediaPlayer(media);
        music.setVolume(calcVolume(settings.musicVolume));
        musics.put(name, music);
    }


    public void playSound(String name){
        AudioClip sound = getSound(name);
        if(sound == null) return;
        sound.setVolume(calcVolume(settings.soundVolume));
        sound.play();
    }

    public AudioClip getSound(String name){
        if(!sounds.containsKey(name)) loadSound(name);
        return sounds.get(name);
    }

    private void loadSound(String name){
        String path = SrcPaths.getPathToSounds() + name;
        URL url = getClass().getResource(path);

        AudioClip sound = new AudioClip(url.toString());
        sound.setVolume(calcVolume(settings.soundVolume));
        sounds.put(name, sound);
    }


    public void setMasterVolume(float v){
        settings.masterVolume = v;
        applyVolume();
    }

    public void setMusicVolume(float v){
        settings.musicVolume = v;
        applyVolume();
    }

    public void setSoundVolume(float v){
        settings.soundVolume = v;
        applyVolume();
    }


    private void applyVolume(){
        applyMusicsVolume();
        applySoundVolume();
    }

    private void applyMusicsVolume(){
        float realMusicVolume = calcVolume(settings.musicVolume);
        for (MediaPlayer music : musics.values()){{
            music.setVolume(realMusicVolume);
        }}
    }

    private void applySoundVolume(){
        float realSoundVolume = calcVolume(settings.soundVolume);
        for (AudioClip sound : sounds.values()){{
            sound.setVolume(realSoundVolume);
        }}
    }

    private float calcVolume(float value){
        return settings.masterVolume * value;
    }
}
