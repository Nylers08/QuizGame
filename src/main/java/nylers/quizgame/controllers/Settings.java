package nylers.quizgame.controllers;

import javafx.event.Event;
import javafx.fxml.FXML;
import javafx.scene.control.Slider;
import lombok.Getter;
import nylers.quizgame.core.managers.settings.SettingsSaver;
import nylers.quizgame.core.managers.audioManager.AudioManager;
import nylers.quizgame.core.managers.audioManager.AudioSettings;

public class Settings {

    @Getter private static ViewLoader viewLoader =
            new ViewLoader(Settings.class, "settings");


    private AudioManager audioManager = AudioManager.getInst();

    @FXML private Slider masterSlider;
    @FXML private Slider musicSlider;
    @FXML private Slider soundSlider;


    @FXML
    public void initialize(){
        AudioSettings settings = audioManager.getSettings();

        masterSlider.setValue(settings.masterVolume*100);
        musicSlider.setValue(settings.musicVolume*100);
        soundSlider.setValue(settings.soundVolume*100);

        masterSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            setMasterVolume();
        });

        musicSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            setMusicVolume();
        });

        soundSlider.valueProperty().addListener((obs, oldVal, newVal) -> {
            setSoundVolume();
        });
    }


    @FXML
    public void setMasterVolume(){
        float volume = (float) masterSlider.getValue()/100;
        audioManager.setMasterVolume(volume);
    }

    @FXML
    public void setMusicVolume(){
        float volume = (float) musicSlider.getValue()/100;
        audioManager.setMusicVolume(volume);
    }

    @FXML
    public void setSoundVolume(){
        float volume = (float) soundSlider.getValue()/100;
        audioManager.setSoundVolume(volume);
    }


    @FXML
    public void toMainMenu(Event event){
        MainMenu.getViewLoader().open(event);
        SettingsSaver.getInst().save();
    }
}
