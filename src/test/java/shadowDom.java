import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class shadowDom {
    WebDriver driver;

    @Test
    public void login() {
        driver = new EdgeDriver();
        maximaize();
        navigate("http://watir.com/examples/shadow_dom.html");
        By shadowHost = By.id("shadow_host");
        By input = By.cssSelector("[type=\"text\"]");
        driver.findElement(shadowHost).getShadowRoot().findElement(input).sendKeys("Dalia");

    }


    public void navigate(String URL) {
        driver.navigate().to(URL);
    }

    public void maximaize() {
        driver.manage().window().maximize();
    }
}