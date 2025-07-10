import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.testng.annotations.Test;

public class BroserOptions {
    WebDriver driver;

    @Test
    public void Browseroptions() {
        EdgeOptions options = new EdgeOptions();
        //options.addArguments("--start-maximized");
        options.addArguments("--headless");// headless mode
        options.setBrowserVersion("latest");
        options.addArguments("--guest");
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        driver = new EdgeDriver(options);
        options.setAcceptInsecureCerts(true);//un secre domanins to can run script
        driver.get("https://translate.google.com");
    }
    
}