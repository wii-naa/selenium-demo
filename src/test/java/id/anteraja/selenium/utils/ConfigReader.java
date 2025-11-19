package id.anteraja.selenium.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private final Properties properties;

    /*Constructor untuk membuat konfigurasi dari file*/
    public ConfigReader(String configFilePath) {
        properties = new Properties();
        try {
            FileInputStream fileInputStream = new FileInputStream(configFilePath);
            properties.load(fileInputStream);
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    /*Method untuk mengambil nilai properti berdasarkan keys*/
    public String getProperty(String key){
        return properties.getProperty(key);
    }


    /*static method untuk memuat konfigurasi default*/
    public static ConfigReader loadAppConfig(){
        return  new ConfigReader("src/test/resources/app_config.properties");
    }
}
