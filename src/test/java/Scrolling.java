import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Scrolling {
    WebDriver driver;

    @Test
    public void Scorolling() {
        driver = new EdgeDriver();
        By havdar = By.cssSelector("[alt=\"User Avatar\"]");
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/scrolling.html");
        Actions actions = new Actions(driver);
        //actions.scrollToElement(driver.findElement(By.id("scroll_text"))).perform();
        actions.scrollByAmount(0, 800).perform();
    }
}