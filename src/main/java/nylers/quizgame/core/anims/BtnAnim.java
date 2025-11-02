package nylers.quizgame.core.anims;

import javafx.animation.Interpolator;
import javafx.animation.Transition;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public class BtnAnim {

    // ===== Плавный переход в зелёный (правильный ответ) =====
    public static void playCorrect(Button button) {
        animateGradient(button,
                Color.web("#c89a6b"), Color.web("#a86b3d"), // начальный
                Color.web("#1b5e20"), Color.web("#2e7d32"), // конечный (зелёный)
                "#f1f8e9", "#4caf50"
        );
    }

    // ===== Плавный переход в тёмно-красный (неправильный ответ) =====
    public static void playWrong(Button button) {
        animateGradient(button,
                Color.web("#c89a6b"), Color.web("#a86b3d"), // начальный
                Color.web("#8b0000"), Color.web("#4a0000"), // конечный (тёмно-красный)
                "#ffdddd", "#c62828"
        );
    }

    // ===== Универсальная анимация =====
    private static void animateGradient(Button button,
                                        Color startTop, Color startBottom,
                                        Color endTop, Color endBottom,
                                        String textColor, String borderColor) {

        Transition transition = new Transition() {
            {
                setCycleDuration(Duration.millis(600));
                setInterpolator(Interpolator.EASE_BOTH);
            }

            @Override
            protected void interpolate(double frac) {
                Color currentTop = startTop.interpolate(endTop, frac);
                Color currentBottom = startBottom.interpolate(endBottom, frac);

                String gradient = String.format(
                        "linear-gradient(to bottom, %s, %s)",
                        toRgb(currentTop), toRgb(currentBottom)
                );

                button.setStyle("-fx-background-color: " + gradient + ";" +
                        "-fx-text-fill: " + textColor + ";" +
                        "-fx-border-color: " + borderColor + ";");
            }
        };

        transition.play();
    }

    // ===== Конвертация цвета в rgb() =====
    private static String toRgb(Color color) {
        int r = (int) Math.round(color.getRed() * 255);
        int g = (int) Math.round(color.getGreen() * 255);
        int b = (int) Math.round(color.getBlue() * 255);
        return String.format("rgb(%d,%d,%d)", r, g, b);
    }
}
