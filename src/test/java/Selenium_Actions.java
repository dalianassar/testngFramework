import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Selenium_Actions {
    WebDriver driver;

    @Test
    public void contectClick() {
        driver = new EdgeDriver();
        By rightClick = By.id("riClickBtn");
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        Actions actions = new Actions(driver);
        actions.contextClick(driver.findElement(rightClick)).perform();
    }

    @Test
    public void doubleClick() {
        driver = new EdgeDriver();
        By DoubleClick = By.id("dblClickBtn");
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/mouse.html");
        Actions actions = new Actions(driver);
        actions.doubleClick(driver.findElement(DoubleClick)).perform();

    }

    @Test
    public void Hovering() {
        driver = new EdgeDriver();
        By havdar = By.cssSelector("[alt=\"User Avatar\"]");
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/hovers");
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(havdar)).perform();
    }

    @Test
    public void dragAndDrop() {
        driver = new EdgeDriver();
        By drag = By.cssSelector("[alt=\"my Image\"]");
        By Drop = By.id("dropZone");
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        Actions actions = new Actions(driver);
        actions.dragAndDrop(driver.findElement(drag), driver.findElement(Drop)).perform();
    }

    @Test
    public void clickAndHold() {
        driver = new EdgeDriver();
        By drag = By.cssSelector("[alt=\"my Image\"]");
        By Drop = By.id("dropZone");
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/dragDrop.html");
        Actions actions = new Actions(driver);
        actions.clickAndHold(driver.findElement(drag))
                .moveToElement(driver.findElement(Drop))
                .release()
                .perform();
    }

    @Test
    public void Keys() {
        driver = new EdgeDriver();
        By drag = By.cssSelector("[alt=\"my Image\"]");
        By Drop = By.id("dropZone");
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/key_presses");
        Actions actions = new Actions(driver);
        actions.keyDown(Keys.SHIFT).
                sendKeys(driver.findElement(By.id("")), "dalia")
                .perform();
    }
}