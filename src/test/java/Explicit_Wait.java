import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Explicit_Wait {
    WebDriver driver;

    @Test
    //empty Text :element is found f dom
    // explicit wait with expected conditions
    public void explicitWait() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.tagName("button")).click();
        new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#finish>h4")));
        String TextMessage = driver.findElement(By.cssSelector("#finish>h4")).getText();
        System.out.println(TextMessage);
    }

    @Test
    //explicit wait with lampda expresion
    public void explicitWait3() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");
        driver.findElement(By.tagName("button")).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(d -> d.findElement(By.cssSelector("#finish>h4")).isDisplayed());
        String TextMessage = driver.findElement(By.cssSelector("#finish>h4")).getText();
        System.out.println(TextMessage);

    }

    @Test
    // element no is available f dom retutrned exception
    public void explicitWait2() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dynamic_loading/2");
        driver.findElement(By.tagName("button")).click();
        String TextMessage = driver.findElement(By.cssSelector("#finish>h4")).getText();
        System.out.println(TextMessage);
    }
}