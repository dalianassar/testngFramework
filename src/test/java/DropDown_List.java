import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class DropDown_List {
    WebDriver driver;

    @Test
    // Dropdown menu with  select  Tag
    public void testdropdown() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://the-internet.herokuapp.com/dropdown");
        By dropdown = By.id("dropdown");
        new Select(driver.findElement(dropdown)).selectByValue("2");


    }

    // Dropdown menu with  select  Tag
    @Test
    public void testdropdown2() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/dropDown.html");
        By dropdown = By.className("container");
        new Select(driver.findElement(dropdown)).selectByIndex(0);
        //new Select(driver.findElement(dropdown)).getFirstSelectedOption();
        //new Select(driver.findElement(dropdown)).getOptions().size();


    }

    // Dropdown menu with no select  Tag( Dynamic locator will be the best efficient way
    @Test
    public void testdropdownWithNoselectTag() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("demo");
        By dropdown = By.className("container");
        driver.findElement(dropdown).click();
        By option = By.id("");
        driver.findElement(option).click();


    }
}