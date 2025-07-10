import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;

public class TakeScreenShots {
    WebDriver driver;

    @Test
    public void TakescreenShot() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com.eg/index.html?zx=1751931152947&no_sw_cr=1");
        File Src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        File Des = new File("src/main/resources/google.png");
        try {
            FileUtils.copyFile(Src, Des);
        } catch (IOException e) {
            System.out.println("Error :" + e.getMessage());


        }
    }

    @Test
    public void TakescreenshotForelement() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.google.com.eg/index.html?zx=1751931152947&no_sw_cr=1");
        File Src = driver.findElement(By.cssSelector("svg.lnXdpd")).getScreenshotAs(OutputType.FILE);
        File Des = new File("src/main/resources/googleLogo.png");
        try {
            FileUtils.copyFile(Src, Des);
        } catch (IOException e) {
            System.out.println("Error :" + e.getMessage());


        }
    }


}