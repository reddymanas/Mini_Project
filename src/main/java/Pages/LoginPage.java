package Pages;
import org.openqa.selenium.*;

public class LoginPage {
    WebDriver driver;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String username, String password) throws InterruptedException {
        driver.findElement(By.id("signin")).click();
        Thread.sleep(2000); 
        driver.findElement(By.cssSelector("#username input")).sendKeys(username + "\n");
        driver.findElement(By.cssSelector("#password input")).sendKeys(password + "\n");
        driver.findElement(By.id("login-btn")).click();
        Thread.sleep(3000); 
        System.out.println("Log: Login successful for " + username);
    }
}