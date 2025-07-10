import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.annotations.Test;

import java.io.File;

public class ElementActions {
    WebDriver driver;
    //By Username = (By.id("inputUsername"));
    By Username = new ByChained(By.id("loginForm"), By.id("inputUsername")); //Chained locator estrategy
    By Password = (By.cssSelector("[type=\"password\"]"));// Traditional locatores
    By LoginBotton = RelativeLocator.with(By.tagName("button")).below(Password);// Relative locators
    By LoginFields = new ByAll(By.id("loginForm"), By.cssSelector("[type=\"password\"]"));
    By UploadFile = By.id("id=\"fileInput\"");

    //Test Runner
    @Test
    public void Login() {
        driver = new EdgeDriver();
        maximaize();
        navigate();
        //WebElement Username = driver.findElement(By.id("")); //Stale element reference exception
        driver.findElement(Username).sendKeys("admin");
        //driver.findElement(Username).clear(); //Realocating elemet
        driver.findElement(Password).sendKeys("admin");
        driver.findElement(LoginBotton).click();
        //driver.findElements(LoginFields).getFirst().sendKeys("Dalia ");//Using ByAll
        //driver.findElements(LoginFields).getLast().sendKeys("Salah");//Using ByAll
        //Using WRapping Method
        //retrieveElement(Username).sendKeys("");
        //retrieveElement(Username).clear();
    }

    @Test
    public void uplodFileTC() throws InterruptedException {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        driver.get("https://aa-practice-test-automation.vercel.app/Pages/uploadFile.html");
        String UserHome = System.getProperty("user.dir");
        System.out.println(UserHome);
        driver.findElement(UploadFile).sendKeys(UserHome + File.separator + "main\\src\\resources\\Test.txt");
        driver.quit();

        // WRAPING Method named retriveElemet to diference both of them
        //public WebElement retrieveElement(By by) {
        //return driver.findElement(by);

    }

    public void navigate() {
        driver.navigate().to("https://aa-practice-test-automation.vercel.app/index.html");
    }

    public void maximaize() {
        driver.manage().window().maximize();
    }

}