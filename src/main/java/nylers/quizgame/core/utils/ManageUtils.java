package nylers.quizgame.core.utils;

import nylers.quizgame.core.paths.SrcPaths;
import org.yaml.snakeyaml.Yaml;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;

public class ManageUtils {

    public static int objectToInt(Object object){
        try{
            if(object instanceof Integer i){
                return i;
            }
            return Integer.parseInt(object.toString());
        } catch (Exception e){
            e.fillInStackTrace();
            return 0;
        }
    }

    public static String getPathToCSSFile(String fullFileName){
        return Objects.requireNonNull(ManageUtils.class.getResource(SrcPaths.getPathToCSS() + fullFileName)).toExternalForm();
    }

    public static Map<String, Object> getYamlDataByPath(String  path){
        File file = new File(path);

        try (FileInputStream fis = new FileInputStream(file)) {
            return new Yaml().load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static Map<String, Object> getYamlData(String pathToYaml){
        try(InputStream in = ManageUtils.class.getResourceAsStream(pathToYaml)) {
            return new Yaml().load(in);
        } catch (Exception e){
            e.fillInStackTrace();
            return Collections.emptyMap();
        }
    }

    public static String fetchFileNameWithoutExt(File file){
        return fetchNameWithoutExt(file.getName());
    }

    public static String fetchNameWithoutExt(String name){
        return name.replaceFirst("[.][^.]+$", "");
    }
}
