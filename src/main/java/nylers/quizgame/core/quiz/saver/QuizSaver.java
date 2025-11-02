package nylers.quizgame.core.quiz.saver;

import lombok.SneakyThrows;
import nylers.quizgame.core.managers.UserDirManager;
import nylers.quizgame.core.quiz.Quiz;
import nylers.quizgame.core.quiz.QuizFileScanner;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.Map;

public class QuizSaver {

    @SneakyThrows
    public static void save(Quiz quiz){
        Map<String, Object> data = QuizSaveBuilder.buildSaveData(quiz);
        save(quiz.getId(), data);

        // Перезагружаем список викторин
        QuizFileScanner.getInst().loadQuizIds();
    }

    @SneakyThrows
    private static void save(String quizId, Map<String, Object> data){
        File dir = UserDirManager.getInst().getQuizDir();
        if (!dir.exists()) dir.mkdirs(); // на всякий случай создаём папку

        File file = new File(dir, quizId + ".yml");

        Yaml yaml = new Yaml();

        // Используем try-with-resources + UTF-8
        try (Writer writer = new OutputStreamWriter(
                new FileOutputStream(file),
                StandardCharsets.UTF_8
        )) {
            yaml.dump(data, writer);
        }
    }
}
