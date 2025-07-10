import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Frames {


    WebDriver driver;

    @Test
    public void contectClick() {
        driver = new EdgeDriver();
        By leftFrame = By.id("");
        By Bottom = By.id("");
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/nested_frames");
        //parent< top< left < top< bottom
        System.out.println(driver.findElement(leftFrame).getText());
        driver.switchTo().frame("frame-TOP ").switchTo().frame("frame-left");
        driver.switchTo().defaultContent().switchTo().frame("frame-bottom");
        System.out.println(driver.findElement(Bottom).getText());


    }
}