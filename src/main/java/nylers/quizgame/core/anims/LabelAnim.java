package nylers.quizgame.core.anims;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.control.Label;
import javafx.scene.effect.DropShadow;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class LabelAnim {
    // Храним текущий эффект, чтобы не создавать новый каждый раз
    private static DropShadow glowEffect;

    // Основной метод для воспроизведения анимации
    private static void play(Label label, Color color) {
        if (glowEffect == null) {
            glowEffect = new DropShadow();
            glowEffect.setSpread(0.6);
        }

        glowEffect.setColor(color);
        glowEffect.setRadius(0);
        label.setEffect(glowEffect);

        // Анимация появления свечения
        Timeline timeline = new Timeline(
                new KeyFrame(Duration.ZERO, new KeyValue(glowEffect.radiusProperty(), 0)),
                new KeyFrame(Duration.seconds(0.75), new KeyValue(glowEffect.radiusProperty(), 30))
        );

        timeline.setCycleCount(1);
        timeline.play();

        // Оставляем свечение после окончания
        timeline.setOnFinished(e -> glowEffect.setRadius(30));
    }

    /** 🔹 Свечение зелёным при правильном ответе */
    public static void playCorrect(Label label) {
        play(label, Color.rgb(0,255,0,0.5));
    }

    /** 🔸 Свечение красным при неправильном ответе */
    public static void playWrong(Label label) {
        play(label, Color.rgb(255,0,0,0.5));
    }

    /** ⬜ Удаление свечения */
    public static void removeGlow(Label label) {
        label.setEffect(null);
    }
}
