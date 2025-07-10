import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.locators.RelativeLocator;
import org.openqa.selenium.support.pagefactory.ByAll;
import org.openqa.selenium.support.pagefactory.ByChained;
import org.testng.annotations.Test;

import java.io.File;

public class Enhance_lementActions {
    WebDriver driver;
    //By Username = (By.id("inputUsername"));
    By Username = new ByChained(By.id("loginForm"), By.id("inputUsername")); //Chained locator estrategy
    By Password = (By.cssSelector("[type=\"password\"]"));// Traditional locatores
    By LoginBotton = RelativeLocator.with(By.tagName("button")).below(Password);// Relative locators
    By LoginFields = new ByAll(By.id("loginForm"), By.cssSelector("[type=\"password\"]"));
    By UploadFile = By.id("regularFileInput");

    //Test Runner
    //WebElement Username = driver.findElement(By.id("")); //Stale element reference exception
    //driver.findElements(LoginFields).getFirst().sendKeys("Dalia ");//Using ByAll
    //driver.findElements(LoginFields).getLast().sendKeys("Salah");//Using ByAll
    //Using WRapping Method
    //retrieveElement(Username).sendKeys("");
    //retrieveElement(Username).clear();

    @Test
    public void login() {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/index.html");
        type(Username, "admin");
        type(Password, "admin");
        Clicking(LoginBotton);

    }

    // WRAPING Method named retriveElemet to diference both of them
    //public WebElement retrieveElement(By by) {
    //return driver.findElement(by);
    @Test
    public void uplodFileTC() throws InterruptedException {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/Pages/uploadFile.html");
        uploadingFile(UploadFile, "src\\\\main\\\\resources\\\\Test.txt\"");
    }

    @Test
    public void isEnabled() {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/index.html");
        System.out.println(driver.findElement(Username).isEnabled());
    }

    @Test
    public void getText() {
        driver = new EdgeDriver();
        maximaize();
        navigate("https://aa-practice-test-automation.vercel.app/Pages/about.html");
        By paragraph = By.cssSelector("section > p");
        System.out.println("about text is : " + driver.findElement(paragraph).getText());

    }


    public void navigate(String URL) {
        driver.navigate().to(URL);
    }

    public void maximaize() {
        driver.manage().window().maximize();
    }

    public void Clicking(By by) {
        driver.findElement(by).click();
    }

    public void type(By by, String text) {
        driver.findElement(by).sendKeys(text);
    }

    public void uploadingFile(By by, String filePath) {
        String UserHome = System.getProperty("user.dir");
        System.out.println(UserHome);
        driver.findElement(by).sendKeys(UserHome + File.separator + filePath);
        driver.quit();
    }


}