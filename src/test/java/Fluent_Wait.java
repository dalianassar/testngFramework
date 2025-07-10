import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Fluent_Wait {
    WebDriver driver;

    //Fluent wait is just cusoization from Explicit wait
    // polling every
    // ignoring exception during el time
    // customizing the timeout message
    //changing the total timeout length
    @Test
    public void explicitWait() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.tagName("button")).click();
        new FluentWait<WebDriver>(driver)
                .pollingEvery(Duration.ofMillis(100L))
                .ignoring(ElementNotInteractableException.class)
                .withMessage("element is not visible ")
                .withTimeout(Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish>h4")));
        String TextMessage = driver.findElement(By.cssSelector("#finish>h4")).getText();
        System.out.println(TextMessage);
    }
}