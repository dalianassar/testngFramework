import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.annotations.Test;

public class Get_Element_Info {
    WebDriver driver;

    @Test
    public void getText() {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/Pages/about.html");
        By paragraph = By.cssSelector("section > p");
        System.out.println("about text is : " + driver.findElement(paragraph).getText());

    }

    @Test
    public void isEnabled() {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/index.html");
        By Username = new ByChained(By.id("loginForm"), By.id("inputUsername"));
        System.out.println(driver.findElement(Username).isEnabled());
    }


    public void navigate(String URL) {
        driver.navigate().to(URL);
    }

    public void maximaize() {
        driver.manage().window().maximize();
    }

}