package Utils;

import java.io.FileInputStream;
import java.util.Properties;
import java.io.File;

public class ConfigReader {
    private static Properties prop;

    static {
        try {
            prop = new Properties();
            String path = System.getProperty("user.dir") + File.separator + "src" + 
                          File.separator + "main" + File.separator + "resources" + 
                          File.separator + "config.properties";
            FileInputStream fis = new FileInputStream(path);
            prop.load(fis);
            fis.close();
        } catch (Exception e) {
            System.out.println("LOG: Config file not found, using default URL.");
        }
    }

    public static String getProperty(String key) {
        if (prop != null && prop.containsKey(key)) {
            return prop.getProperty(key);
        }
        return key.equals("url") ? "https://bstackdemo.com/" : null;
    }
}