import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class actionBrowsers2 {
    WebDriver driver;

    @Test
    public void openBrowser() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://example.com ");
        String Url = driver.getCurrentUrl();
        System.out.println("Current url " + Url);
        String Titel = driver.getTitle();
        System.out.println(Titel);
        String source = driver.getPageSource();
        System.out.println("get page source" + source);
        String handle = driver.getWindowHandle();
        System.out.println("curent handle " + handle);
        driver.switchTo().newWindow(WindowType.TAB);
        String handle2 = driver.getWindowHandle();
        System.out.println(handle2);
        driver.quit();
    }

    // diference between close and quit
    @Test
    public void teardown() {
        WebDriver driver = new EdgeDriver();
        driver.get("https://translate.google.com/?sl=en&tl=ar&op=translate");
        driver.switchTo().newWindow(WindowType.TAB);
        driver.close();
   

    }
}