import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Windowhandle {
    WebDriver driver;

    @Test
    public void getwindowHandleTest() {
        driver = new EdgeDriver();
        By clickhere = By.cssSelector(".example>a");
        By newTab = By.cssSelector("body>.example>h3");

        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/windows");
        String parent = driver.getWindowHandle(); // the internet
        driver.findElement(clickhere).click();
        String child = driver.getWindowHandles().toArray()[1].toString();// 2 handeles (the internet - new window)
        driver.switchTo().window(child);
        System.out.println(driver.findElement(newTab).getText());
        driver.switchTo().window(parent);
        System.out.println(driver.findElement(clickhere).getText());
        // driver.switchTo().newWindow(WindowType.TAB)
        // .navigate().to("google");


    }
}