package nylers.quizgame.core.managers.imageManger;

import lombok.Getter;
import lombok.Setter;
import nylers.quizgame.core.managers.UserDirManager;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ImageManager {

    private static ImageManager inst;

    @Getter @Setter private Map<String, NamedImage> images;

    public ImageManager(){
        loadAllImages();
    }

    public static ImageManager getInst(){
        if(inst == null){
            inst = new ImageManager();
        }
        return inst;
    }


    public ArrayList<NamedImage> getAllImages(){
        if(images == null || images.isEmpty()){
            loadAllImages();
        }
        return new ArrayList<>(images.values());
    }

    public boolean existImg(String imgName){
        return images.containsKey(imgName);
    }


    public void loadAllImages(){
        Map<String, NamedImage> loadImages = ImageLoader.getInst().loadAllImages();
        if(loadImages.isEmpty()){
            images = new HashMap<>();
        } else {
            images = loadImages;
        }
    }

    public void addImage(String fileName, NamedImage image){
        images.put(fileName, image);
    }

    public NamedImage getImage(String fileName){
        if(!images.containsKey(fileName)){
            NamedImage image = ImageLoader.getInst().loadByPath(buildPath(fileName));
            images.put(image.getName(), image);
        }
        return images.get(fileName);
    }

    public NamedImage getImageFromSrc(String fileName){
        if(!images.containsKey(fileName)){
            NamedImage image = ImageLoader.getInst().loadByName(fileName);
            images.put(fileName, image);
        }
        return images.get(fileName);
    }


    private String buildPath(String fileName){
        File dir = UserDirManager.getInst().getImagesDir();
        return dir.getPath() + "/" + fileName;
    }
}
