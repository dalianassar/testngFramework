import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

import java.io.File;

public class uploadFile {
    WebDriver driver;
    By UploadFile = By.id("regularFileInput");

    //Test Runner
    @Test
    public void uplodFileTC() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/uploadFile.html");
        String UserHome = System.getProperty("user.dir");
        System.out.println(UserHome);
        driver.findElement(UploadFile).sendKeys(UserHome + File.separator + "src\\main\\resources\\Test.txt");


    }


}