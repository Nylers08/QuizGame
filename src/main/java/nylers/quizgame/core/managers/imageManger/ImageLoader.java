package nylers.quizgame.core.managers.imageManger;

import lombok.SneakyThrows;
import nylers.quizgame.core.managers.UserDirManager;
import nylers.quizgame.core.paths.SrcPaths;

import java.io.File;
import java.net.URL;
import java.util.*;

public class ImageLoader {

    private static ImageLoader inst;


    public static ImageLoader getInst(){
        if(inst == null){
            inst = new ImageLoader();
        }
        return inst;
    }


    @SneakyThrows
    public Map<String, NamedImage> loadAllImages(){
        //Map<String, NamedImage> images = loadAllFromSrc();
        //Map<String, NamedImage> dirImages = loadAllFromUserDir();

        Map<String, NamedImage> images = loadAllFromUserDir();

        return images;
    }

//    @SneakyThrows
//    public Map<String, NamedImage> loadAllFromSrc(){
//        String pathToFolder = getClass().getResource(SrcPaths.getPathToImage()).toURI().getPath();
//        File folder = new File(pathToFolder);
//        File[] imgFiles = folder.listFiles();
//
//        if(imgFiles == null) return Collections.emptyMap();
//
//        Map<String, NamedImage> images = new HashMap<>();
//        for (File file : imgFiles){
//            String fileName = file.getName();
//            NamedImage image = loadByName(fileName);
//            images.put(fileName, image);
//        }
//
//        return images;
//    }

    public Map<String, NamedImage> loadAllFromUserDir(){
        File dir = UserDirManager.getInst().getImagesDir();
        File[] imgFiles = dir.listFiles();

        if(imgFiles == null) return Collections.emptyMap();

        Map<String, NamedImage> images = new HashMap<>();
        for (File file : imgFiles){
            String path = file.getPath();
            NamedImage image =  loadByPath(path);
            images.put(image.getName(), image);
        }

        return images;
    }

    public NamedImage loadByName(String imgName){
        URL url = Objects.requireNonNull(getClass().getResource(SrcPaths.getPathToImage() + imgName));
        return new NamedImage(
                Objects.requireNonNull(getClass().getResource(SrcPaths.getPathToImage() + imgName)));
    }

    public NamedImage loadByPath(String path){
        return new NamedImage(path);
    }
}
