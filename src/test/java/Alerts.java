import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Alerts {
    WebDriver driver;
    By jsconfirm = By.cssSelector("[onclick=\"jsAlert()\"]");
    By jsdimiss = By.cssSelector("[onclick=\"jsConfirm()\"]");
    By jsentertext = By.cssSelector("[onclick=\"jsPrompt()\"]");

    @Test
    public void JSConfirm() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(jsconfirm).click();
        driver.switchTo().alert().accept();


    }

    @Test
    public void JSDismiss() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(jsdimiss).click();
        driver.switchTo().alert().dismiss();
        //new Actions(driver).keyDown(Keys.ENTER).perform();
    }

    @Test
    public void JSenterText() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(jsentertext).click();
        driver.switchTo().alert().sendKeys("dalia");
        driver.switchTo().alert().accept();
    }

    @Test
    public void GetText() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/javascript_alerts");
        driver.findElement(jsconfirm).click();
        driver.switchTo().alert().accept();
        String textMessage = driver.switchTo().alert().getText();
        System.out.println(textMessage);
    }
}