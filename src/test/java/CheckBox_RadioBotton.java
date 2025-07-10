import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class CheckBox_RadioBotton {

    WebDriver driver;
    By noFanClub = By.id("noClub");
    By AhlychecBox = By.id("Ahly");

    @Test
    public void checkBox() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        System.out.println(driver.findElement(AhlychecBox).isSelected());
        driver.findElement(noFanClub).click();
        driver.findElement(AhlychecBox).click();
        System.out.println(driver.findElement(AhlychecBox).isSelected());

    }

    @Test
    public void Radio() {
        By radio1 = By.id("radio-button-1");
        By radio2 = By.id("radio-button-2");
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/checkbox_Radio.html");
        System.out.println(driver.findElement(radio1).isSelected());
        driver.findElement(radio1).click();
        //driver.findElement(radio2).click();
        System.out.println(driver.findElement(radio1).isSelected());


    }
}