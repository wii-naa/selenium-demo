package id.anteraja.selenium.utils;

import id.anteraja.selenium.base.BaseTest;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Screenshots extends BaseTest {

    static String screenshotDir = System.getProperty("user.dir") + File.separator + "target" + File.separator + "screenshots";

    public void takeScreenshot(String fileName){
        WebDriver driver = getDriver();

        File screenshotFolder = new File(screenshotDir);
        if (!screenshotFolder.exists()){
            screenshotFolder.mkdirs();
        }

        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File dest = new File(screenshotFolder, fileName + ".png");

        try {
            FileHandler.copy(src, dest);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }

    @Attachment(value = "screenshot", type = "image/png", fileExtension = ".png")
    public byte[] attachScreenshotPNG(String fileName) throws IOException{
        Path path = Paths.get(System.getProperty("user.dir"), "target", "screenshots", fileName+".png");

        return Files.readAllBytes(path);
    }
}
