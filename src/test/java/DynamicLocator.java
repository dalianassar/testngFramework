import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class DynamicLocator {
    WebDriver driver;

    @Test
    public void daynamicLocator() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://jqueryui.com/");
        driver.findElement();


    }
}