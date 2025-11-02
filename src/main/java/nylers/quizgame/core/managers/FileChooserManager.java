package nylers.quizgame.core.managers;

import javafx.stage.FileChooser;
import javafx.stage.Stage;
import lombok.SneakyThrows;
import nylers.quizgame.core.managers.imageManger.ImageManager;
import nylers.quizgame.core.managers.imageManger.NamedImage;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileChooserManager {

    @SneakyThrows
    public static NamedImage openImgChooser(Stage stage){
        FileChooser chooser = new FileChooser();
        chooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Изображения", "*.png", "*.jpg", "*.jpeg")
        );
        File file = chooser.showOpenDialog(stage);

        if(file != null){
            File imagesDir = UserDirManager.getInst().getImagesDir();

            String baseName = file.getName();
            String name = baseName;

            // пока есть картинка с таким именем — добавляем "I" перед расширением
            while(ImageManager.getInst().existImg(name)){
                int dotIndex = baseName.lastIndexOf(".");
                String ext = baseName.substring(dotIndex);           // например .png
                String fileNameWithoutExt = name.substring(0, name.lastIndexOf("."));

                name = fileNameWithoutExt + "I" + ext;
            }

            Path dest = imagesDir.toPath().resolve(name);
            Files.copy(file.toPath(), dest, StandardCopyOption.REPLACE_EXISTING);

            NamedImage image = ImageManager.getInst().getImage(name);
            return image;
        }

        return null;
    }
}
