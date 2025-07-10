import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class actionBroseres {
    WebDriver driver;

    @Test
    public void testCase() {
        driver = new EdgeDriver();
        navicateTo("https://www.google.com");
        navicateTo("https://www.ping.com");
        navigateBack();
        navigateFrward();
        Refresh();
        setPositions();
        maximize();
        minimize();


    }

    public void navicateTo(String url) {
        driver.navigate().to(url);
    }

    public void navigateBack() {
        driver.navigate().back();
    }

    public void navigateFrward() {
        driver.navigate().forward();
    }

    public void Refresh() {
        driver.navigate().refresh();
    }

    public void maximize() {
        driver.manage().window().maximize();
    }

    public void minimize() {
        driver.manage().window().minimize();
    }


    public void setPositions() {
        // Correct way to create a Point object
        //Point point = new Point(100, 100);
        driver.manage().window().setPosition(new Point(100, 100));

        // public void setSize(){
        //   Dimension dim = new Dimension(1024, 798);
        //   driver.manage().window().setSize(dim);
        //


    }
}